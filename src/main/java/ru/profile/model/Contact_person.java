package ru.profile.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "contact_person", schema = "public")

public class Contact_person {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_contact_person")
    private Long id;

    @Column(name = "name_person")
    private String name_person;

    @Column(name = "lastname_person")
    private String lastname_person;

    @Column(name = "patronymic_person")
    private String patronymic_person;

    @Column(name = "direction_person")
    private String direction_person;

    @Column(name = "phone_person")
    private String phone_person;

}
