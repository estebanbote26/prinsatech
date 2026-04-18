package com.prinsatech.production.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.prinsatech.production.entity.ProductCategory;

public interface ProductCategoryRepository extends JpaRepository<ProductCategory, Long> {
}

