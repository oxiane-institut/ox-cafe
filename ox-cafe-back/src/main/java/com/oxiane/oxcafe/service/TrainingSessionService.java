package com.oxiane.oxcafe.service;
import com.oxiane.oxcafe.model.TrainingSession;
import com.oxiane.oxcafe.repository.TrainingSessionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TrainingSessionService {

    @Autowired
    private TrainingSessionRepository repository;

    public TrainingSession createSession(TrainingSession session) {
        // session.setStatus("inactive");
        // TODO: Call Coder Master API to create Coder Session VM
        return repository.save(session);
    }

    public TrainingSession deploySession(Long id) {
        TrainingSession session = repository.findById(id).orElseThrow();
        // TODO: Call Coder Session API to create VMs
        // session.setStatus("active");
        return repository.save(session);
    }

    public TrainingSession decommissionSession(Long id) {
        TrainingSession session = repository.findById(id).orElseThrow();
        // session.setStatus("inactive");
        // TODO: Call Coder Session API to delete VMs...
        return repository.save(session);
    }

    public void removeSession(Long id) {
        // TODO: Call Coder Master API to delete Coder Session VM
        repository.deleteById(id);
    }

    public TrainingSession addTrainee(Long id, String trainee) {
        TrainingSession session = repository.findById(id).orElseThrow();
//        session.getTrainees().add(trainee);
//        if (session.getStatus().equals("active")) {
//            // TODO: Call Coder Session API to add VM for the new trainee
//        }
        return repository.save(session);
    }

    public TrainingSession removeTrainee(Long sessionId, String trainee) {
        TrainingSession session = repository.findById(sessionId).orElseThrow();
//        session.getTrainees().remove(trainee);
//        if (session.getStatus().equals("active")) {
//            // TODO: Call Coder Session API to remove VM for the trainee
//        }
        return repository.save(session);
    }

    public TrainingSession editSession(Long sessionId, TrainingSession updatedSession) {
        TrainingSession session = repository.findById(sessionId).orElseThrow();
//        session.setName(updatedSession.getName());
//        session.setTrainees(updatedSession.getTrainees());
        return repository.save(session);
    }

    public List<TrainingSession> listSessions() {
        return repository.findAll();
    }
}
