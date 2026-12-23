package dev.elton.netops;

import java.net.URI;
import java.security.Principal;
import java.util.List;
import java.util.Map;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api")
class IncidentController {
    private final IncidentService service;
    IncidentController(IncidentService service) { this.service=service; }

    @GetMapping("/csrf")
    Map<String,String> csrf(CsrfToken token) { return Map.of("parameter",token.getParameterName(),"token",token.getToken()); }
    @GetMapping("/session")
    Map<String,Object> session(Authentication auth, CsrfToken csrf) {
        return Map.of("username", auth.getName(), "operator", auth.getAuthorities().stream()
            .anyMatch(a -> a.getAuthority().equals("ROLE_OPERATOR")), "csrfHeader",csrf.getHeaderName(),"csrfToken",csrf.getToken());
    }
    @GetMapping("/incidents")
    List<Incident> incidents(@RequestParam(defaultValue="0") int page) {
        if (page < 0 || page > 10000) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Invalid page");
        return service.list(page);
    }
    @GetMapping("/incidents/{id}")
    Incident incident(@PathVariable long id) { return service.get(id); }
    @PostMapping("/incidents")
    ResponseEntity<Incident> create(@Valid @RequestBody Incident.Create input, Principal principal) {
        Incident saved=service.create(input,principal.getName());
        return ResponseEntity.created(URI.create("/api/incidents/"+saved.id())).body(saved);
    }
    @PatchMapping("/incidents/{id}/status")
    Incident status(@PathVariable long id,@Valid @RequestBody Incident.Transition input,Principal principal) {
        return service.transition(id,input,principal.getName());
    }
    @GetMapping("/incidents/{id}/timeline")
    List<Incident.Event> timeline(@PathVariable long id) { return service.timeline(id); }
}
