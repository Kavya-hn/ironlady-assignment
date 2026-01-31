package com.ironlady.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ironlady.entity.QualifiedLead;
import com.ironlady.repository.QualifiedLeadRepository;

@Service
public class QualifiedLeadService {

    private final QualifiedLeadRepository repository;
    private final LeadQualificationService aiService;

    public QualifiedLeadService(QualifiedLeadRepository repository,
                                LeadQualificationService aiService) {
        this.repository = repository;
        this.aiService = aiService;
    }
    

    // CREATE
    public QualifiedLead createLead(QualifiedLead lead) {

        // Prevent duplicate email
        if (repository.existsByEmail(lead.getEmail())) {
            throw new RuntimeException("Lead already exists with this email");
        }

        // Prevent duplicate phone
        if (repository.existsByPhone(lead.getPhone())) {
            throw new RuntimeException("Lead already exists with this phone");
        }

        aiService.applyAiLogic(lead);
        return repository.save(lead);
    }

    // READ
    public List<QualifiedLead> getAllLeads() {
        return repository.findAll();
    }


    public QualifiedLead save(QualifiedLead lead) {

        QualifiedLead existing =
            repository.findByEmailAndPhone(lead.getEmail(), lead.getPhone())
                      .orElse(null);

        if (existing != null) {
            lead.setId(existing.getId()); // UPDATE instead of INSERT
        }

        aiService.applyAiLogic(lead);
        return repository.save(lead);
    }


        public QualifiedLead findByEmailAndPhone(String email, String phone) {
            return repository.findByEmailAndPhone(email, phone).orElse(null);
        }
    
}
