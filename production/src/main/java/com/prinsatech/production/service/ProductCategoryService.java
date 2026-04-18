package com.prinsatech.production.service;

import java.util.List;
import com.prinsatech.production.dto.ProductCategoryRequestDTO;
import com.prinsatech.production.dto.ProductCategoryResponseDTO;
import com.prinsatech.production.dto.ProductSubcategoryDTO;
import com.prinsatech.production.dto.ProductSubcategoryRequestDTO;

public interface ProductCategoryService {
    
    ProductCategoryResponseDTO create(ProductCategoryRequestDTO dto);

    List<ProductCategoryResponseDTO> findAll();

    ProductCategoryResponseDTO findById(Long id);

    void delete(Long id);

    ProductSubcategoryDTO createSubcategory(ProductSubcategoryRequestDTO dto);

}
