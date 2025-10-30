package org.pcworld.microservicea.controllers;

import org.pcworld.microservicea.service.BasicRestTemplateService;
import org.pcworld.microservicea.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/client")
@CrossOrigin(origins = "*")
public class ClientController {

    @Autowired
    private BasicRestTemplateService basicService;

    // === ENDPOINTS FONCTIONNALITÉS DE BASE ===

    @GetMapping("/users/{id}")
    public User getUserById(@PathVariable Long id) {
        return basicService.getUserById(id);
    }

    @GetMapping("/users/{id}/details")
    public ResponseEntity<User> getUserWithDetails(@PathVariable Long id) {
        return basicService.getUserWithDetails(id);
    }

    @GetMapping("/users")
    public List<User> getAllUsers() {
        return basicService.getAllUsers();
    }

    @GetMapping("/users/department/{department}")
    public List<User> getUsersByDepartment(@PathVariable String department) {
        return basicService.getUsersByDepartment(department);
    }

    @PostMapping("/users")
    public User createUser(@RequestBody User user) {
        return basicService.createUser(user);
    }

    @PostMapping("/users/with-response")
    public ResponseEntity<User> createUserWithResponse(@RequestBody User user) {
        return basicService.createUserWithResponse(user);
    }

    @PutMapping("/users/{id}")
    public void updateUser(@PathVariable Long id, @RequestBody User user) {
        basicService.updateUser(id, user);
    }

    @DeleteMapping("/users/{id}")
    public void deleteUser(@PathVariable Long id) {
        basicService.deleteUser(id);
    }

}