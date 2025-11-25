package br.com.events.deyvisson.events.controller;

import br.com.events.deyvisson.events.model.Session;
import br.com.events.deyvisson.events.repository.ISessionRepository;
import br.com.events.deyvisson.events.services.session.ISessionService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class SessionController {

    private ISessionService service;

    public SessionController(ISessionService service) {
        this.service = service;
    }

    @PostMapping("/session")
    public ResponseEntity<Session> add(@RequestBody Session session) {
        return ResponseEntity.status(201).body(service.save(session));
    }

    @GetMapping("/session/{id}")
    public ResponseEntity<Session> findSessionById(@PathVariable Integer id) {
        return ResponseEntity.status(200).body(service.findSessionById(id));
    }

    @GetMapping("/session")
    public ResponseEntity<List<Session>> findAllSessions() {
        return ResponseEntity.status(200).body(service.findAllSessions());
    }
}
