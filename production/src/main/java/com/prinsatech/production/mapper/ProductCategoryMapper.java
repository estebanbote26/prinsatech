package com.prinsatech.production.mapper;

import java.util.List;
import java.util.stream.Collectors;
import com.prinsatech.production.dto.ProductCategoryResponseDTO;
import com.prinsatech.production.dto.ProductSubcategoryDTO;
import com.prinsatech.production.entity.ProductCategory;
import com.prinsatech.production.entity.ProductSubcategory;

public class ProductCategoryMapper {
    public static ProductCategoryResponseDTO toDTO(ProductCategory entity){
        ProductCategoryResponseDTO dto = new ProductCategoryResponseDTO();
        dto.setId(entity.getId());
        dto.setName(entity.getName());
        dto.setDescription(entity.getDescription());

        if(entity.getProductSubcategories() != null){
            List<ProductSubcategoryDTO> subs = entity.getProductSubcategories()
                .stream()
                .map(ProductCategoryMapper::toSubDTO)
                .collect(Collectors.toList());

            dto.setSubcategories(subs);
        }

        return dto;
    }
    public static ProductSubcategoryDTO toSubDTO(ProductSubcategory sub) {
        ProductSubcategoryDTO dto = new ProductSubcategoryDTO();
        dto.setId(sub.getId());
        dto.setName(sub.getName());
        return dto;
    }
}
