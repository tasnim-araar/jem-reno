// src/main/java/com/example/electricite/repository/ServiceRepository.java
package com.example.electricite.repository;

import com.example.electricite.model.CompanyService;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompanyServiceRepository extends JpaRepository<CompanyService, Long> {
}