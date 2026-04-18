package com.prinsatech.production.dto;

import java.util.List;

public class ProductCategoryResponseDTO {
    private Long id;
    private String name;
    private String description;

    private List<ProductSubcategoryDTO> subcategories;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<ProductSubcategoryDTO> getSubcategories() {
        return subcategories;
    }

    public void setSubcategories(List<ProductSubcategoryDTO> subcategories) {
        this.subcategories = subcategories;
    }

}
