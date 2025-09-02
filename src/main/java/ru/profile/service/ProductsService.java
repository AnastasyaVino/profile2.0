package ru.profile.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.profile.dto.ProductsRequestDTO;
import ru.profile.exception.EntityNotFoundException;
import ru.profile.mapper.ProductsMapper;
import ru.profile.model.Company;
import ru.profile.model.Products;
import ru.profile.repository.CompanyRepository;
import ru.profile.repository.ProductsRepository;

@Service
@RequiredArgsConstructor
public class ProductsService {

    private final ProductsRepository productsRepository;
    private final CompanyRepository companyRepository;
    private final ProductsMapper productsMapper;


    public Products getProducts(Long id) {

        return productsRepository.getProductsById(id).
                orElseThrow(() -> new EntityNotFoundException("Пролдукт с id" + id + "не найден!"));
    }

    public Long addProducts(ProductsRequestDTO dto) {
        Company company = companyRepository.findById(dto.getIdCompany())
                .orElseThrow(() -> new EntityNotFoundException("Компания с id " + dto.getIdCompany() + " не найден!"));

        Products product = productsMapper.toProducts(dto);
        product.setCompany(company);

        Products save = productsRepository.save(product);
        return save.getId();
    }

    public Long putProducts(Long id, ProductsRequestDTO dto) {
        Products exstingProduct = productsRepository.findById(id)
                .orElseThrow(()->new EntityNotFoundException("Продукт с id"+ id+ "не найден!"));

        Company company = companyRepository.findById(dto.getIdCompany())
                .orElseThrow(()->new EntityNotFoundException("Продукт с id"+ id+ "не найден!"));

        exstingProduct.setNameProducts(dto.getNameProducts());
        exstingProduct.setCompany(company);

        Products put = productsRepository.save(exstingProduct);
        return put.getId();
    }

    public void delProducts(Long id) {
        if (!productsRepository.existsById(id)) {
            throw new EntityNotFoundException("Продукт с id" + id + "не найден!");
        }
        productsRepository.deleteById(id);
    }
}