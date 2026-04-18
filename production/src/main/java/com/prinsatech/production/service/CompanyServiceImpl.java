package com.prinsatech.production.service;


import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import java.util.List;
import com.prinsatech.production.dto.CompanyRequestDTO;
import com.prinsatech.production.dto.CompanyResponseDTO;
import com.prinsatech.production.entity.Company;
import com.prinsatech.production.mapper.CompanyMapper;
import com.prinsatech.production.repository.CompanyRepository;


@Service
@RequiredArgsConstructor
public class CompanyServiceImpl implements CompanyService{

    private final CompanyRepository repository;

    @Override
    public CompanyResponseDTO create(CompanyRequestDTO dto) {

        Company company = CompanyMapper.toEntity(dto);

        return CompanyMapper.toDTO(repository.save(company));
    }

    @Override
    public List<CompanyResponseDTO> findAll() {
        return repository.findAll()
                .stream()
                .map(CompanyMapper::toDTO)
                .toList();
    }

    @Override
    public CompanyResponseDTO findById(Long id) {

        Company company = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Company not found"));

        return CompanyMapper.toDTO(company);
    }

    @Override
    public void delete(Long id) {

        Company company = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Company not found"));

        company.setActive(false);
        repository.save(company);
    }

}
