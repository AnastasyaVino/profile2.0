package ru.profile.dto;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.validator.constraints.URL;

@Getter
@Setter
public class CompanyRequestDTO {

    @Size(min = 1, max = 100, message =  "Название компании должно быть от 1-го до 100 символов!" )
    @NotBlank(message = "Название компании не может быть пустым!")
    private String name_company;

    @Size(min = 1, max = 1000, message =  "Имя должно быть от 1-го до 100 символов!" )
    private String description_company;

    private Boolean activity_company;

    @Size(min = 16, max = 18, message =  "Надежность компании должно быть от 16 до 18 символов!" )
    @NotBlank(message = "Надежность компании не может быть пустой!")
    private String reliability_company;

    @URL(message = "Неверный формат")
    private String link_to_vk_company;

    @URL(message = "Неверный формат")
    private String link_to_the_website_company;

    @Size(min = 1, max = 100, message =  "Статус компании должно быть от 1-го до 100 символов!" )
    @NotBlank(message = "Статус компании не может быть пустым!")
    private String status_company;

    @Size(min = 13, max = 13, message =  "Название компании должно состоять из 13 символов!" )
    @NotBlank(message = "ОГРН компании не может быть пустым!")
    private String ogrn_company;

    @Size(min = 10, max = 12, message =  "ИНН компании должно быть от 10 до 12 символов!" )
    @NotBlank(message = "ИНН компании не может быть пустым!")
    private String tin_company;

    @Size(min = 9, max = 9, message =  "КПП компании должно состоять из 9 символов!" )
    @NotBlank(message = "КПП компании не может быть пустым!")
    private String pkp_company;

    @Size(min = 8, max = 10, message =  "ОКПО компании должно быть от 8 до 10 символов!" )
    @NotBlank(message = "ОКПО компании не может быть пустым!")
    private String okpo_company;

    @Size(min = 1, max = 100, message =  "Адрес компании должен быть от 1-го до 100 символов!" )
    @NotBlank(message = "Адрес компании не может быть пустым!")
    private String legal_address_company;
}
