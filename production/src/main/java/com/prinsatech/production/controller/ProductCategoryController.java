package com.prinsatech.production.controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;
import com.prinsatech.production.dto.ProductCategoryRequestDTO;
import com.prinsatech.production.dto.ProductCategoryResponseDTO;
import com.prinsatech.production.dto.ProductSubcategoryDTO;
import com.prinsatech.production.dto.ProductSubcategoryRequestDTO;
import com.prinsatech.production.service.ProductCategoryService;

@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
public class ProductCategoryController {

    private final ProductCategoryService service;

    @PostMapping
    public ProductCategoryResponseDTO create(@RequestBody ProductCategoryRequestDTO dto) {
        return service.create(dto);
    }

    @GetMapping
    public List<ProductCategoryResponseDTO> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public ProductCategoryResponseDTO findById(@PathVariable Long id) {
        return service.findById(id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    // Crear subcategoría
    @PostMapping("/subcategories")
    public ProductSubcategoryDTO createSub(@RequestBody ProductSubcategoryRequestDTO dto) {
        return service.createSubcategory(dto);
    }

}
