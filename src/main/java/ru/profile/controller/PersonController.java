package ru.profile.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import ru.profile.dto.Contact_personRequestDTO;
import ru.profile.dto.Contact_personResponseDTO;
import ru.profile.mapper.PersonMapper;
import ru.profile.service.PersonService;

@Validated
@RestController
@RequestMapping("/api/person")
@RequiredArgsConstructor
public class PersonController {
    private final PersonService contact_personService;
    private final PersonMapper personMapper;

        @GetMapping("/{id}")
        public ResponseEntity<Contact_personResponseDTO> getContact_person(@PathVariable (name = "id") Long id){
            return new ResponseEntity<>(
                    personMapper.toPersonResponseDTO(contact_personService.getContact_person(id)), HttpStatus.OK);
        }


        @PostMapping ("")
        public ResponseEntity<Long>  addContact_person (@Valid @RequestBody Contact_personRequestDTO contact_personRequestDTO){
            return new ResponseEntity<>(
                    contact_personService.addContact_person(personMapper.toContact_person(contact_personRequestDTO)), HttpStatus.CREATED);
        }


        @PutMapping("/{id}")
        public ResponseEntity<Long> putContact_person(@PathVariable(name = "id") Long id,
                                                      @RequestBody Contact_personRequestDTO contact_personRequestDTO) {
            return new ResponseEntity<>(
                    contact_personService.putContact_person(id, personMapper.toContact_person(contact_personRequestDTO)), HttpStatus.OK);
        }


        @DeleteMapping("/{id}")
        public  ResponseEntity<Void> delContact_person (@PathVariable("id")  Long id){

            contact_personService.delContact_person(id);
            return new ResponseEntity<>(HttpStatus.OK);
        }
    }




