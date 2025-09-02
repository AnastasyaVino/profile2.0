package ru.profile.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import ru.profile.dto.ContactPersonRequestDTO;
import ru.profile.dto.ContactPersonResponseDTO;
import ru.profile.mapper.PersonMapper;
import ru.profile.service.PersonService;

@Validated
@RestController
@RequestMapping("/api/person")
@RequiredArgsConstructor
public class PersonController {
    private final PersonService contactPersonService;
    private final PersonMapper personMapper;

        @GetMapping("/{id}")
        public ResponseEntity<ContactPersonResponseDTO> getContactPerson(@PathVariable (name = "id") Long id){
            return new ResponseEntity<>(
                    personMapper.toPersonResponseDTO(contactPersonService.getContactPerson(id)), HttpStatus.OK);
        }


        @PostMapping ("")
        public ResponseEntity<Long>  addContactPerson (@Valid @RequestBody ContactPersonRequestDTO contactPersonRequestDTO){
            return new ResponseEntity<>(
                    contactPersonService.addContactPerson(contactPersonRequestDTO), HttpStatus.CREATED);
        }


        @PutMapping("/{id}")
        public ResponseEntity<Long> putContactPerson(@PathVariable(name = "id") Long id,
                                                      @RequestBody ContactPersonRequestDTO contactPersonRequestDTO) {
            return new ResponseEntity<>(
                    contactPersonService.putContactPerson(id, contactPersonRequestDTO), HttpStatus.OK);
        }


        @DeleteMapping("/{id}")
        public  ResponseEntity<Void> delContactPerson (@PathVariable("id")  Long id){

            contactPersonService.delContactPerson(id);
            return new ResponseEntity<>(HttpStatus.OK);
        }
    }




