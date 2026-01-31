package com.ironlady.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ironlady.entity.QualifiedLead;
import com.ironlady.service.QualifiedLeadService;

@RestController
@RequestMapping("/api/ai-leads")
@CrossOrigin("*")
public class QualifiedLeadController {

    private final QualifiedLeadService service;

    public QualifiedLeadController(QualifiedLeadService service) {
        this.service = service;
    }

    // CREATE OR UPDATE LEAD (USED BY CHATBOT)
    @PostMapping
    public QualifiedLead saveLead(@RequestBody QualifiedLead lead) {
        return service.save(lead);
    }

    // CHECK EXISTING LEAD
    @PostMapping("/check")
    public QualifiedLead checkExisting(@RequestBody QualifiedLead lead) {
        return service.findByEmailAndPhone(lead.getEmail(), lead.getPhone());
    }

    // VIEW ALL (ADMIN / INTERNAL)
    @GetMapping
    public List<QualifiedLead> getAll() {
        return service.getAllLeads();
    }
}
 
