// src/main/java/com/example/electricite/controller/ServiceController.java
package com.example.electricite.Controller;

import com.example.electricite.service.CompanyServiceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/services")
public class ServiceController {

    private final CompanyServiceService serviceService;

    @Autowired
    public ServiceController(CompanyServiceService serviceService) {
        this.serviceService = serviceService;
    }

    @GetMapping
    public ResponseEntity<List<com.example.electricite.model.CompanyService>> getAllServices() {
        return ResponseEntity.ok(serviceService.getAllServices());
    }

    @PostMapping
    public ResponseEntity<com.example.electricite.model.CompanyService> createService(@RequestBody com.example.electricite.model.CompanyService service) {
        return ResponseEntity.ok(serviceService.createService(service));
    }
}