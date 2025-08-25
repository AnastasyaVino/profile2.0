package ru.profile.controller;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import ru.profile.dto.ProductsRequestDTO;
import ru.profile.dto.ProductsResponseDTO;
import ru.profile.mapper.ProductsMapper;
import ru.profile.model.Products;
import ru.profile.service.ProductsService;

@Validated
@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductsController {
    private final ProductsService productsService;
    private final ProductsMapper productsMapper;

    @GetMapping("/{id}")
    public ResponseEntity<ProductsResponseDTO> getProducts(@PathVariable (name = "id") Long id){
        return new ResponseEntity<>(
                productsMapper.toProductsResponseDTO(productsService.getProducts(id)), HttpStatus.OK);
    }


    @PostMapping ("")
    public ResponseEntity<Long>  addProducts (@Valid @RequestBody ProductsRequestDTO productsRequestDTO){
        return new ResponseEntity<>(
                productsService.addProducts(productsMapper.toProducts(productsRequestDTO)), HttpStatus.CREATED);
    }


    @PutMapping("/{id}")
    public ResponseEntity<Long> putProducts(@PathVariable(name = "id") Long id,
                                            @RequestBody ProductsRequestDTO productsRequestDTO) {
        return new ResponseEntity<>(
                productsService.putProducts(id, productsMapper.toProducts(productsRequestDTO)), HttpStatus.OK);
    }


    @DeleteMapping("/{id}")
    public  ResponseEntity<Void>  delProducts (@PathVariable("id")  Long id){

        productsService.delProducts(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
