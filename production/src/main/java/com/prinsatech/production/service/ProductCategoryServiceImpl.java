package com.prinsatech.production.service;

import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import java.util.List;
import com.prinsatech.production.dto.ProductCategoryRequestDTO;
import com.prinsatech.production.dto.ProductCategoryResponseDTO;
import com.prinsatech.production.dto.ProductSubcategoryDTO;
import com.prinsatech.production.dto.ProductSubcategoryRequestDTO;
import com.prinsatech.production.entity.ProductCategory;
import com.prinsatech.production.entity.ProductSubcategory;
import com.prinsatech.production.mapper.ProductCategoryMapper;
import com.prinsatech.production.repository.ProductCategoryRepository;
import com.prinsatech.production.repository.ProductSubcategoryRepository;


@Service
@RequiredArgsConstructor
public class ProductCategoryServiceImpl implements ProductCategoryService {

    private final ProductCategoryRepository categoryRepository;
    private final ProductSubcategoryRepository subcategoryRepository;

    @Override
    public ProductCategoryResponseDTO create(ProductCategoryRequestDTO dto) {

        ProductCategory category = new ProductCategory();
        category.setName(dto.getName());
        category.setDescription(dto.getDescription());
        category.setActive(true);

        return ProductCategoryMapper.toDTO(categoryRepository.save(category));
    }

    @Override
    public List<ProductCategoryResponseDTO> findAll() {
        return categoryRepository.findAll()
                .stream()
                .map(ProductCategoryMapper::toDTO)
                .toList();
    }

    @Override
    public ProductCategoryResponseDTO findById(Long id) {
        ProductCategory category = categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found"));

        return ProductCategoryMapper.toDTO(category);
    }

    @Override
    public void delete(Long id) {
        ProductCategory category = categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found"));

        category.setActive(false);
        categoryRepository.save(category);
    }

    @Override
    public ProductSubcategoryDTO createSubcategory(ProductSubcategoryRequestDTO dto) {

        ProductCategory category = categoryRepository.findById(dto.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found"));

        ProductSubcategory sub = new ProductSubcategory();
        sub.setName(dto.getName());
        sub.setCategory(category);

        return ProductCategoryMapper.toSubDTO(subcategoryRepository.save(sub));
    }

}
