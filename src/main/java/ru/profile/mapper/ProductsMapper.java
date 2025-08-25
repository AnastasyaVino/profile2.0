package ru.profile.mapper;

import org.mapstruct.Mapper;
import ru.profile.dto.ProductsRequestDTO;
import ru.profile.dto.ProductsResponseDTO;
import org.mapstruct.Mapping;
import ru.profile.model.Products;


@Mapper(componentModel = "spring")
public interface ProductsMapper {

    @Mapping(target = "id", ignore = true) // Игнорируем id при создании из DTO
    Products toProducts (ProductsRequestDTO productsRequestDTO);

    ProductsResponseDTO toProductsResponseDTO(Products products);
}