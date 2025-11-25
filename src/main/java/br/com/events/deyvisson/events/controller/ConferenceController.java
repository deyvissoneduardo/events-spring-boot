package br.com.events.deyvisson.events.controller;

import br.com.events.deyvisson.events.model.Conference;
import br.com.events.deyvisson.events.services.conference.IConferenceService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ConferenceController {

    private IConferenceService service;
    public ConferenceController(IConferenceService service) {
        this.service = service;
    }

    @PostMapping("/conference")
    public ResponseEntity<Conference> saveConference(@RequestBody Conference conference) {
        return ResponseEntity.status(201).body(service.createConference(conference));
    }

    @GetMapping("/conference")
    public ResponseEntity<List<Conference>> findAllConferences() {
        return ResponseEntity.ok(service.findAllConferences());
    }

    @GetMapping("/conference/{id}")
    public ResponseEntity<Conference> findAllConferencesById(@PathVariable Integer id) {
        return ResponseEntity.ok(service.findConferenceById(id));
    }
}
