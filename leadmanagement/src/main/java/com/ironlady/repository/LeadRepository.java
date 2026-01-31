package com.ironlady.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import com.ironlady.entity.Lead;

public interface LeadRepository extends JpaRepository<Lead, Long> {
}
