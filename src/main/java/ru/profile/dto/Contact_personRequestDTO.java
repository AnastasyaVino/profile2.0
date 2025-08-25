package ru.profile.dto;

import jakarta.persistence.Column;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Contact_personRequestDTO {

    @Size(min = 1, max = 100, message =  "Имя должно быть от 1-го до 100 символов!" )
    @NotBlank(message = "Имя не может быть пустым!")
    private String name_person;

    @Size(min = 1, max = 100, message =  "Фамилия должна быть от 1-го до 100 символов!" )
    @NotBlank(message = "Фамилия не может быть пустым!")
    private String lastname_person;

    @Size(min = 1, max = 100, message =  "Отчество должно быть от 1-го до 100 символов" )
    private String patronymic_person;

    @Size(min = 1, max = 100, message =  "Направление работы должно быть от 1-го до 100 символов" )
    @NotBlank(message = "Напрвление работы не может быть пустым")
    private String direction_person;

    @Pattern(regexp = "^\\+?[0-9. ()-]{10,25}$", message = "Неверный формат телефона")
    @NotBlank(message = "Телефон не может быть пустым")
    private String phone_person;
}
