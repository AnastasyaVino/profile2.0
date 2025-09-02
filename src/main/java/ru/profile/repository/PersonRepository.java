package ru.profile.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.profile.model.ContactPerson;
import java.util.Optional;

public interface PersonRepository extends JpaRepository<ContactPerson, Long> {
    Optional<ContactPerson> getPersonById(Long id);
}
