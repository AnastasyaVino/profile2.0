package ru.profile.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.profile.exception.EntityNotFoundException;
import ru.profile.model.Products;
import ru.profile.repository.ProductsRepository;

@Service
@RequiredArgsConstructor
public class ProductsService {

    private final ProductsRepository personRepository;

    public Products getProducts(Long id) {

        return personRepository.getProductsById(id).
                orElseThrow(() -> new EntityNotFoundException("Products with id" + id + "not found"));
    }

    public Long addProducts(Products products) {

        return personRepository.save(products).getId();
    }

    public Long putProducts(Long id, Products products) {
        if (!personRepository.existsById(id)){
            throw new EntityNotFoundException("Продукт с id"+ id+ "не найден!");
        }
        products.setId(id);
        return personRepository.save(products).getId();
    }

    public void delProducts(Long id) {
        if (!personRepository.existsById(id)) {
            throw new EntityNotFoundException("Продукт с id" + id + "не найден!");
        }
        personRepository.deleteById(id);
    }
}