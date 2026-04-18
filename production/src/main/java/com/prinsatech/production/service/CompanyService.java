package com.prinsatech.production.service;

import java.util.List;
import com.prinsatech.production.dto.CompanyRequestDTO;
import com.prinsatech.production.dto.CompanyResponseDTO;

public interface CompanyService {

    CompanyResponseDTO create(CompanyRequestDTO dto);

    List<CompanyResponseDTO> findAll();

    CompanyResponseDTO findById(Long id);

    void delete(Long id);

    

}
