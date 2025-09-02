package ru.profile.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.profile.dto.ContactPersonRequestDTO;
import ru.profile.exception.EntityNotFoundException;
import ru.profile.mapper.PersonMapper;
import ru.profile.model.Company;
import ru.profile.model.ContactPerson;
import ru.profile.repository.CompanyRepository;
import ru.profile.repository.PersonRepository;

@Service
@RequiredArgsConstructor
public class PersonService {

    private final PersonRepository personRepository;
    private final CompanyRepository companyRepository;
    private final PersonMapper personMapper;

    public ContactPerson getContactPerson(Long id) {

        return personRepository.getPersonById(id).
                orElseThrow(() -> new EntityNotFoundException("Контакт с id" + id + "не найден!"));
    }

    public  Long addContactPerson(ContactPersonRequestDTO dto) {
        Company company = companyRepository.findById(dto.getIdCompany())
                .orElseThrow(() -> new EntityNotFoundException("Контакт с id " + dto.getIdCompany() + " не найден!"));

        ContactPerson contactPerson = personMapper.toContactPerson(dto);
        contactPerson.setCompany(company);

        ContactPerson save = personRepository.save(contactPerson);
        return save.getId();
    }

    public Long putContactPerson(Long id, ContactPersonRequestDTO dto) {
        ContactPerson existingPerson = personRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Контакт с id" + id + "не найден!"));

        Company company = companyRepository.findById(dto.getIdCompany())
                .orElseThrow(() -> new EntityNotFoundException("Конткт с id" + id + "не найден!"));

        existingPerson.setNamePerson(dto.getNamePerson());
        existingPerson.setLastnamePerson(dto.getLastnamePerson());
        existingPerson.setPatronymicPerson(dto.getPatronymicPerson());
        existingPerson.setPhonePerson(dto.getPhonePerson());
        existingPerson.setDirectionPerson(dto.getDirectionPerson());
        existingPerson.setCompany(company);

        ContactPerson put = personRepository.save(existingPerson);
        return put.getId();
    }

    public void delContactPerson(Long id) {
        if (!personRepository.existsById(id)){
            throw new EntityNotFoundException("Контакт с id" + id + "не найден!");
        }

        personRepository.deleteById(id);
    }
}
