package ru.profile.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.profile.exception.EntityNotFoundException;
import ru.profile.model.Contact_person;
import ru.profile.repository.PersonRepository;

@Service
@RequiredArgsConstructor
public class PersonService {

    private final PersonRepository personRepository;

    public Contact_person getContact_person(Long id) {

        return personRepository.getPersonById(id).
                orElseThrow(() -> new EntityNotFoundException("Contact_person with id" + id + "not found"));
    }

    public Long addContact_person(Contact_person contact_person) {

        return personRepository.save(contact_person).getId();
    }

    public Long putContact_person(Long id, Contact_person contact_person) {
        if (!personRepository.existsById(id)) {
            throw new EntityNotFoundException("Продукт с id" + id + "не найден!");
        }
        contact_person.setId(id);
        return personRepository.save(contact_person).getId();
    }
    public void delContact_person(Long id) {
        if (!personRepository.existsById(id)){
            throw new EntityNotFoundException("Продукт с id" + id + "не найден!");
        }

        personRepository.deleteById(id);
    }
}
