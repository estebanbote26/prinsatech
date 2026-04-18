package com.prinsatech.production.mapper;

import com.prinsatech.production.dto.CompanyRequestDTO;
import com.prinsatech.production.dto.CompanyResponseDTO;
import com.prinsatech.production.entity.Company;

public class CompanyMapper {
        public static Company toEntity(CompanyRequestDTO dto) {

        Company company = new Company();
        company.setName(dto.getName());
        company.setTaxId(dto.getTaxId());
        company.setTaxIdType(dto.getTaxIdType());
        company.setEmail(dto.getEmail());
        company.setPhone(dto.getPhone());
        company.setAddress(dto.getAddress());

        return company;
    }

    public static CompanyResponseDTO toDTO(Company entity) {

        CompanyResponseDTO dto = new CompanyResponseDTO();
        dto.setId(entity.getId());
        dto.setName(entity.getName());
        dto.setTaxId(entity.getTaxId());
        dto.setTaxIdType(entity.getTaxIdType());
        dto.setEmail(entity.getEmail());
        dto.setPhone(entity.getPhone());
        dto.setAddress(entity.getAddress());
        dto.setActive(entity.isActive());

        return dto;
    }

}
