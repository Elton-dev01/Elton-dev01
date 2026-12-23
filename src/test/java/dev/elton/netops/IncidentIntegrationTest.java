package dev.elton.netops;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.jdbc.core.simple.JdbcClient;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@AutoConfigureMockMvc
class IncidentIntegrationTest {
    @Autowired MockMvc mvc;
    @Autowired JdbcClient db;
    private static final String VALID = "{\"title\":\"Synthetic link outage\",\"site\":\"Demo POP\",\"severity\":\"HIGH\"}";

    private long createIncident() throws Exception {
        String location = mvc.perform(post("/api/incidents").with(user("operator").roles("OPERATOR"))
            .with(csrf()).contentType("application/json").content(VALID))
            .andExpect(status().isCreated()).andExpect(jsonPath("$.status").value("OPEN"))
            .andReturn().getResponse().getHeader("Location");
        return Long.parseLong(location.substring(location.lastIndexOf('/')+1));
    }
    @Test void anonymousCannotRead() throws Exception {
        mvc.perform(get("/api/incidents")).andExpect(status().is3xxRedirection());
    }
    @Test void viewerCannotCreate() throws Exception {
        mvc.perform(post("/api/incidents").with(user("viewer").roles("VIEWER")).with(csrf())
            .contentType("application/json").content(VALID)).andExpect(status().isForbidden());
    }
    @Test void missingCsrfRejected() throws Exception {
        mvc.perform(post("/api/incidents").with(user("operator").roles("OPERATOR"))
            .contentType("application/json").content(VALID)).andExpect(status().isForbidden());
    }
    @Test void invalidInputRejected() throws Exception {
        mvc.perform(post("/api/incidents").with(user("operator").roles("OPERATOR")).with(csrf())
            .contentType("application/json").content("{\"title\":\" \",\"site\":\"Demo\",\"severity\":\"HIGH\"}"))
            .andExpect(status().isBadRequest());
    }
    @Test void transitionRecordsAuditAndRejectsStaleVersion() throws Exception {
        long id = createIncident();
        String body = "{\"status\":\"INVESTIGATING\",\"version\":0,\"note\":\"Checked uplink\"}";
        mvc.perform(patch("/api/incidents/"+id+"/status").with(user("operator").roles("OPERATOR")).with(csrf())
            .contentType("application/json").content(body)).andExpect(status().isOk())
            .andExpect(jsonPath("$.version").value(1));
        mvc.perform(patch("/api/incidents/"+id+"/status").with(user("operator").roles("OPERATOR")).with(csrf())
            .contentType("application/json").content(body)).andExpect(status().isConflict());
        mvc.perform(get("/api/incidents/"+id+"/timeline").with(user("viewer").roles("VIEWER")))
            .andExpect(status().isOk()).andExpect(jsonPath("$.length()").value(2))
            .andExpect(jsonPath("$[1].actor").value("operator")).andExpect(jsonPath("$[1].toStatus").value("INVESTIGATING"));
        assertThat(db.sql("select count(*) from incident_events where incident_id=:id").param("id",id)
            .query(Long.class).single()).isEqualTo(2L);
    }
    @Test void invalidStateTransitionRejected() throws Exception {
        long id = createIncident();
        mvc.perform(patch("/api/incidents/"+id+"/status").with(user("operator").roles("OPERATOR")).with(csrf())
          .contentType("application/json").content("{\"status\":\"RESOLVED\",\"version\":0,\"note\":\"Skip\"}"))
          .andExpect(status().isConflict());
    }
    @Test void viewerCanReadButCannotTransition() throws Exception {
        long id=createIncident();
        mvc.perform(get("/api/incidents/"+id).with(user("viewer").roles("VIEWER"))).andExpect(status().isOk());
        mvc.perform(patch("/api/incidents/"+id+"/status").with(user("viewer").roles("VIEWER")).with(csrf())
            .contentType("application/json").content("{\"status\":\"INVESTIGATING\",\"version\":0,\"note\":\"No\"}"))
            .andExpect(status().isForbidden());
    }
}
