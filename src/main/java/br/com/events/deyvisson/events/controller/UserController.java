package br.com.events.deyvisson.events.controller;

import br.com.events.deyvisson.events.model.User;
import br.com.events.deyvisson.events.services.user.IUserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class UserController {
    private IUserService service;

    public UserController(IUserService service) {
        this.service = service;
    }

    @PostMapping("/user")
    public ResponseEntity<User> save(@RequestBody User user) {
        return ResponseEntity.status(201).body(service.save(user));
    }

    @GetMapping("/user/{id}")
    public ResponseEntity<User> findUserById(@PathVariable Integer id) {
        return ResponseEntity.status(200).body(service.findUserById(id));
    }

    @GetMapping("/user")
    public ResponseEntity<List<User>> findAllUsers() {
        return ResponseEntity.status(200).body(service.findAllUsers())  ;
    }


}
