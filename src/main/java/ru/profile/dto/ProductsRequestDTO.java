package ru.profile.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductsRequestDTO {
    @Size(min = 1, max = 100, message =  "Название проудкта должно быть от 1-го до 100 символов!" )
    @NotBlank(message = "Название продукта не может быть пустым!")
    private String nameProducts;

    @NotNull(message = "ID компании обязательно")
    private Long idCompany;
}
