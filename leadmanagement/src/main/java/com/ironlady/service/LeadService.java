package com.ironlady.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ironlady.entity.Lead;
import com.ironlady.repository.LeadRepository;

@Service
public class LeadService {

    private final LeadRepository repository;

    public LeadService(LeadRepository repository) {
        this.repository = repository;
    }

    public List<Lead> getAllLeads() {
        return repository.findAll();
    }

    public Lead saveLead(Lead lead) {
        // Business Logic: Default status for new entries
        if (lead.getStatus() == null) lead.setStatus("NEW");
        return repository.save(lead);
    }

    public void deleteLead(Long id) {
        repository.deleteById(id);
    }

    public Lead updateLeadStatus(Long id, String status) {
        Lead lead = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Lead not found"));
        lead.setStatus(status);
        return repository.save(lead);
    }

    // WINNING FEATURE: Personalized AI Logic
    public String generateFollowUp(Long id) {
        Lead lead = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Lead not found"));
        
        String name = lead.getName();
        String program = lead.getProgram();

        return switch (lead.getStatus().toUpperCase()) {
            case "NEW" -> String.format(
                "Hi %s! We saw your interest in the %s program. At Iron Lady, we help women reach the top 0.1%% of leadership. Are you free for a 5-minute breakthrough call tomorrow?", 
                name, program);
                
            case "CONTACTED" -> String.format(
                "Hello %s, following up on our conversation regarding %s. Many leaders in our community found our recent webinar helpful. Would you like the link?", 
                name, program);
                
            case "ENROLLED" -> String.format(
                "Welcome to the community, %s! Your journey in %s begins now. Have you completed your leadership diagnostic test yet?", 
                name, program);
                
            default -> "Hi " + name + ", how can we support your leadership journey today?";
        };
    }
}