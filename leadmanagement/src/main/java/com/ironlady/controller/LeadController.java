package com.ironlady.controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;
import com.ironlady.entity.Lead;
import com.ironlady.service.LeadService;

@CrossOrigin(origins = "*") // Allows testing from any local port
@RestController
@RequestMapping("/leads")
public class LeadController {

    private final LeadService service;

    public LeadController(LeadService service) {
        this.service = service;
    }

    @PostMapping
    public Lead addLead(@RequestBody Lead lead) {
        return service.saveLead(lead);
    }

    @GetMapping
    public List<Lead> getAllLeads() {
        return service.getAllLeads();
    }

    @DeleteMapping("/{id}")
    public void deleteLead(@PathVariable Long id) {
        service.deleteLead(id);
    }
    
    @PutMapping("/{id}/status/{status}")
    public Lead updateLeadStatus(@PathVariable Long id, @PathVariable String status) {
        return service.updateLeadStatus(id, status);
    }

    @GetMapping("/followup/{id}")
    public String generateFollowUp(@PathVariable Long id) {
        return service.generateFollowUp(id);
    }
}