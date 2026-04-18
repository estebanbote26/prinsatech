package com.prinsatech.production.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.prinsatech.production.entity.Company;

public interface CompanyRepository extends JpaRepository<Company, Long> {

    Optional<Company> findByTaxId(String taxId);

}
