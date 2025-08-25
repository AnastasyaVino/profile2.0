package ru.profile.mapper;

import org.mapstruct.Mapper;
import ru.profile.dto.CompanyRequestDTO;
import ru.profile.dto.CompanyResponseDTO;
import ru.profile.model.Company;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CompanyMapper {

    @Mapping(target = "id", ignore = true) // Игнорируем id при создании из DTO
    Company toCompany(CompanyRequestDTO companyRequestDTO);

    CompanyResponseDTO toCompanyResponseDTO(Company company);
}