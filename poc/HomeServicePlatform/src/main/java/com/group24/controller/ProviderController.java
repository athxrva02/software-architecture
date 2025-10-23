package com.group24.controller;

import com.group24.dto.ProviderDTO;
import com.group24.dto.ServiceDTO;
import com.group24.service.ProviderService;
import com.group24.entity.Providers;
import com.group24.entity.Services;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;


@RestController
@RequestMapping("/provider")
@Log4j2
public class ProviderController {
    @Autowired
    private ProviderService providerService;

    @PostMapping("/details")
    public ResponseEntity<String> register(@RequestBody ProviderDTO dto) {
        providerService.saveProvider(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body("Provider Details entered successfully");
    }

    @GetMapping("/all-users")
    public ResponseEntity<List<Providers>> allUsers() {
        try {
            List<Providers> providersList = providerService.getAllUsers();
            return ResponseEntity.ok(providersList);
        } catch (Exception e) {
            log.error(e);
            return null;
        }
    }

    @GetMapping("/all-services")
    public ResponseEntity<List<ServiceDTO>> allServices() {
        try {
            List<ServiceDTO> servicesList = providerService.getAllServices();
            return ResponseEntity.ok(servicesList);
        } catch (Exception e) {
            log.error(e);
            return null;
        }
    }
    @GetMapping("/clear")
    public ResponseEntity<String> clearAll()
    {
        try
        {
            providerService.clearAll();
            return ResponseEntity.ok("Data Successfully Cleared");
        } catch (Exception e) {
            log.error(e);
            return null;
        }
    }

    @GetMapping("/{id}/name")
    public ResponseEntity<Map<String, String>> getProviderName(@PathVariable String id) {
        String name = providerService.getDisplayNameById(id);
        return ResponseEntity.ok(Map.of("id", id, "name", name));
    }
}


