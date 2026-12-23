package dev.elton.netops;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.OffsetDateTime;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import io.micrometer.core.instrument.MeterRegistry;

@Service
class IncidentService {
    private final JdbcClient db;
    private final MeterRegistry metrics;
    IncidentService(JdbcClient db, MeterRegistry metrics) { this.db = db; this.metrics = metrics; }

    private static Incident map(ResultSet rs, int row) throws SQLException {
        return new Incident(rs.getLong("id"),rs.getString("title"),rs.getString("site"),
            Incident.Severity.valueOf(rs.getString("severity")), Incident.Status.valueOf(rs.getString("status")),
            rs.getString("created_by"),rs.getObject("created_at", OffsetDateTime.class),rs.getLong("version"));
    }

    List<Incident> list(int page) {
        return db.sql("select * from incidents order by id desc limit 50 offset :offset")
            .param("offset", (long) page * 50).query(IncidentService::map).list();
    }
    Incident get(long id) {
        return db.sql("select * from incidents where id=:id").param("id",id)
            .query(IncidentService::map).optional()
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Incident not found"));
    }
    @Transactional
    Incident create(Incident.Create input, String actor) {
        Incident incident = db.sql("""
            insert into incidents(title,site,severity,status,created_by)
            values(:title,:site,:severity,'OPEN',:actor) returning *
            """).param("title",input.title().strip()).param("site",input.site().strip())
            .param("severity",input.severity().name()).param("actor",actor)
            .query(IncidentService::map).single();
        db.sql("insert into incident_events(incident_id,to_status,actor,note) values(:id,'OPEN',:actor,'Incident created')")
            .param("id",incident.id()).param("actor",actor).update();
        return incident;
    }
    @Transactional
    Incident transition(long id, Incident.Transition input, String actor) {
        Incident before = get(id);
        if (before.version() != input.version()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,"Incident changed; reload it");
        }
        if (!before.status().canMoveTo(input.status())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,"Invalid status transition");
        }
        int count = db.sql("update incidents set status=:status,version=version+1 where id=:id and version=:version")
            .param("status",input.status().name()).param("id",id).param("version",input.version()).update();
        if (count != 1) throw new ResponseStatusException(HttpStatus.CONFLICT,"Incident changed; reload it");
        db.sql("""
            insert into incident_events(incident_id,from_status,to_status,actor,note)
            values(:id,:previous,:next,:actor,:note)
            """).param("id",id).param("previous",before.status().name()).param("next",input.status().name())
            .param("actor",actor).param("note",input.note().strip()).update();
        metrics.counter("netops.incident.transition.requests", "status", input.status().name()).increment();
        return get(id);
    }
    List<Incident.Event> timeline(long id) {
        get(id);
        return db.sql("select * from incident_events where incident_id=:id order by id")
            .param("id",id).query((rs,row) -> {
                String previous = rs.getString("from_status");
                return new Incident.Event(rs.getLong("id"),previous == null ? null : Incident.Status.valueOf(previous),
                    Incident.Status.valueOf(rs.getString("to_status")),rs.getString("actor"),rs.getString("note"),
                    rs.getObject("occurred_at",OffsetDateTime.class));
            }).list();
    }
}
