package ru.profile.mapper;

import org.mapstruct.Mapper;
import ru.profile.dto.Contact_personRequestDTO;
import ru.profile.dto.Contact_personResponseDTO;
import ru.profile.model.Contact_person;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PersonMapper {

    @Mapping(target = "id", ignore = true) // Игнорируем id при создании из DTO
    Contact_person toContact_person(Contact_personRequestDTO personRequestDTO);

    Contact_personResponseDTO toPersonResponseDTO(Contact_person contact_person);
}