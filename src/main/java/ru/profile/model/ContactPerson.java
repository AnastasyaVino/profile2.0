package ru.profile.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "contact_person", schema = "public")

public class ContactPerson {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_contact_person")
    private Long id;

    @Column(name = "name_person")
    private String namePerson;

    @Column(name = "lastname_person")
    private String lastnamePerson;

    @Column(name = "patronymic_person")
    private String patronymicPerson;

    @Column(name = "direction_person")
    private String directionPerson;

    @Column(name = "phone_person")
    private String phonePerson;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_company", referencedColumnName = "id_company")
    private Company company;
}
