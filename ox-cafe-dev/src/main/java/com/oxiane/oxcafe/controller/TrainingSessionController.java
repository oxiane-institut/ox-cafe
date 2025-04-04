package com.oxiane.oxcafe.controller;

import com.oxiane.oxcafe.model.TrainingSession;
import com.oxiane.oxcafe.service.TrainingSessionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sessions")
public class TrainingSessionController {

    @Autowired
    private TrainingSessionService service;

    @PostMapping
    public TrainingSession createSession(@RequestBody TrainingSession session) {
        return service.createSession(session);
    }

    @PostMapping("/{id}/deploy")
    public TrainingSession deploySession(@PathVariable Long id) {
        return service.deploySession(id);
    }

    @PostMapping("/{id}/decommission")
    public TrainingSession decommissionSession(@PathVariable Long id) {
        return service.decommissionSession(id);
    }

    @DeleteMapping("/{id}")
    public void removeSession(@PathVariable Long id) {
        service.removeSession(id);
    }

    @PostMapping("/{id}/trainees")
    public TrainingSession addTrainee(@PathVariable Long id, @RequestBody String trainee) {
        return service.addTrainee(id, trainee);
    }

    @DeleteMapping("/{id}/trainees/{trainee}")
    public TrainingSession removeTrainee(@PathVariable Long id, @PathVariable String trainee) {
        return service.removeTrainee(id, trainee);
    }

    @PutMapping("/{id}")
    public TrainingSession editSession(@PathVariable Long id, @RequestBody TrainingSession updatedSession) {
        return service.editSession(id, updatedSession);
    }

    @GetMapping
    public List<TrainingSession> listSessions() {
        return service.listSessions();
    }
}
