package ru.profile.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.profile.model.Contact_person;
import java.util.Optional;

public interface PersonRepository extends JpaRepository<Contact_person, Long> {
    Optional<Contact_person> getPersonById(Long id);
}
