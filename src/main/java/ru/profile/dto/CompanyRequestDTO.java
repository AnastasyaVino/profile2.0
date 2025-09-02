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
    private String nameCompany;

    @Size(min = 1, max = 1000, message =  "Имя должно быть от 1-го до 100 символов!" )
    private String descriptionCompany;

    private Boolean activityCompany;

    @NotBlank(message = "Надежность компании не может быть пустой!")
    private String reliabilityCompany;


    @URL(message = "Неверный формат")
    private String linkToVkCompany;

    @URL(message = "Неверный формат")
    private String linkToTheWebsiteCompany;

    @NotBlank(message = "Статус компании не может быть пустым!")
    private String statusCompany;

    @Size(min = 13, max = 13, message =  "ОГРН должно состоять из 13 символов!" )
    @NotBlank(message = "ОГРН компании не может быть пустым!")
    private String ogrnCompany;

    @Size(min = 10, max = 12, message =  "ИНН компании должно быть от 10 до 12 символов!" )
    @NotBlank(message = "ИНН компании не может быть пустым!")
    private String tinCompany;

    @Size(min = 9, max = 9, message =  "КПП компании должно состоять из 9 символов!" )
    @NotBlank(message = "КПП компании не может быть пустым!")
    private String pkpCompany;

    @Size(min = 8, max = 10, message =  "ОКПО компании должно быть от 8 до 10 символов!" )
    @NotBlank(message = "ОКПО компании не может быть пустым!")
    private String okpoCompany;

    @Size(min = 1, max = 100, message =  "Адрес компании должен быть от 1-го до 100 символов!" )
    @NotBlank(message = "Адрес компании не может быть пустым!")
    private String legalAddressCompany;
}
