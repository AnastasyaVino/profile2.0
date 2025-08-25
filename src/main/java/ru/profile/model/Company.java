package ru.profile.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "company", schema = "public")
public class Company {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_company")
    private Long id;

    @Column(name = "name_company")
    private String name_company;

    @Column(name = "description_company")
    private String description_company;

    @Column(name = "activity_company")
    private Boolean activity_company;

    @Column(name = "reliability_company")
    private String reliability_company;

    @Column(name = "link_to_vk_company")
    private String link_to_vk_company;

    @Column(name = "link_to_the_website_company")
    private String link_to_the_website_company;

    @Column(name = "status_company")
    private String status_company;

    @Column(name = "ogrn_company")
    private String ogrn_company;

    @Column(name = "tin_company")
    private String tin_company;

    @Column(name = "pkp_company")
    private String pkp_company;

    @Column(name = "okpo_company")
    private String okpo_company;

    @Column(name = "legal_address_company")
    private String legal_address_company;
}
