package ru.profile.mapper;

import org.mapstruct.Mapper;
import ru.profile.dto.ContactPersonRequestDTO;
import ru.profile.dto.ContactPersonResponseDTO;
import ru.profile.model.ContactPerson;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PersonMapper {

    @Mapping(target = "id", ignore = true) // Игнорируем id при создании из DTO
    ContactPerson toContactPerson(ContactPersonRequestDTO personRequestDTO);

    ContactPersonResponseDTO toPersonResponseDTO(ContactPerson contactPerson);
}