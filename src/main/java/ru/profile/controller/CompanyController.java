package ru.profile.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import ru.profile.dto.CompanyRequestDTO;
import ru.profile.dto.CompanyResponseDTO;
import ru.profile.mapper.CompanyMapper;
import ru.profile.model.Company;
import ru.profile.service.CompanyService;

@Validated
@RestController
@RequestMapping("/api/company")
@RequiredArgsConstructor
public class CompanyController {
    private final CompanyService companyService;
    private final CompanyMapper companyMapper;

    @GetMapping("/{id}")
    public ResponseEntity<CompanyResponseDTO> getCompany(@PathVariable (name = "id") Long id){
        return new ResponseEntity<>(
                companyMapper.toCompanyResponseDTO(companyService.getCompany(id)), HttpStatus.OK);
    }


    @PostMapping ("")
    public ResponseEntity<Long>  addCompany (@Valid @RequestBody CompanyRequestDTO companyRequestDTO){
        return new ResponseEntity<>(
                companyService.addCompany(companyMapper.toCompany(companyRequestDTO)), HttpStatus.CREATED);
    }


    @PutMapping("/{id}")
    public ResponseEntity<Long> putCompany(@PathVariable(name = "id") Long id,
                                           @RequestBody CompanyRequestDTO companyRequestDTO) {
        return new ResponseEntity<>(
                companyService.putCompany(id, companyMapper.toCompany(companyRequestDTO)), HttpStatus.OK);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delCompany (@PathVariable("id")  Long id){

        companyService.delCompany(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}




