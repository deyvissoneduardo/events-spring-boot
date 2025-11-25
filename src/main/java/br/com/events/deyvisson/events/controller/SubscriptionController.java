package br.com.events.deyvisson.events.controller;

import br.com.events.deyvisson.events.model.Session;
import br.com.events.deyvisson.events.model.Subscription;
import br.com.events.deyvisson.events.model.User;
import br.com.events.deyvisson.events.services.subscription.ISubscriptionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class SubscriptionController {
    private final ISubscriptionService service;

    public SubscriptionController(ISubscriptionService service) {
        this.service = service;
    }

    @PostMapping("/subscriptions")
    public ResponseEntity<Subscription> add(@RequestBody Subscription subscription) {
        return  ResponseEntity.status(201).body(service.save(subscription));
    }

    @GetMapping("/subscriptions/user/{userId}")
    public ResponseEntity<List<Subscription>> findAllUser(@PathVariable Integer userId) {
        User user = new User();
        user.setUserId(userId);
        return ResponseEntity.ok(service.findAllByUser(user));
    }

    @GetMapping("/subscriptions/session/{sessionId}")
    public ResponseEntity<List<Subscription>> findAllSession(@PathVariable Integer sessionId) {
        Session session = new Session();
        session.setIdSession(sessionId);
        return ResponseEntity.ok(service.findAllBySession(session));
    }
}
