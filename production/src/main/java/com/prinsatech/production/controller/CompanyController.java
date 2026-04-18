package com.prinsatech.production.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.prinsatech.production.dto.CompanyRequestDTO;
import com.prinsatech.production.dto.CompanyResponseDTO;
import com.prinsatech.production.service.CompanyService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/companies")
@RequiredArgsConstructor
public class CompanyController {
    
    private final CompanyService service;

    @PostMapping
    public CompanyResponseDTO create(@RequestBody CompanyRequestDTO dto) {
        return service.create(dto);
    }

    @GetMapping
    public List<CompanyResponseDTO> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public CompanyResponseDTO findById(@PathVariable Long id) {
        return service.findById(id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
    

}
