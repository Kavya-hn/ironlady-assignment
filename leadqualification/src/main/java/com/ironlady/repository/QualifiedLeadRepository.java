package com.ironlady.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.ironlady.entity.QualifiedLead;

@Repository
public interface QualifiedLeadRepository extends JpaRepository<QualifiedLead, Long> {

    // Optional but powerful (real-world use)
    boolean existsByEmail(String email);

    boolean existsByPhone(String phone);
    Optional<QualifiedLead> findByEmailAndPhone(String email, String phone);
}
