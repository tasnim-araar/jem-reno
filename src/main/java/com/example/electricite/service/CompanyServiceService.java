// src/main/java/com/example/electricite/service/ServiceService.java
package com.example.electricite.service;

import com.example.electricite.repository.CompanyServiceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CompanyServiceService {

    private final CompanyServiceRepository serviceRepository;

    @Autowired
    public CompanyServiceService(CompanyServiceRepository serviceRepository) {
        this.serviceRepository = serviceRepository;
    }

    public List<com.example.electricite.model.CompanyService> getAllServices() {
        return serviceRepository.findAll();
    }

    public com.example.electricite.model.CompanyService createService(com.example.electricite.model.CompanyService service) {
        return serviceRepository.save(service);
    }
}