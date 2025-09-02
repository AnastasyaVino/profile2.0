package ru.profile.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.io.Serial;
import java.util.ArrayList;
import java.util.List;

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
    private String nameCompany;

    @Column(name = "description_company")
    private String descriptionCompany;

    @Column(name = "activity_company")
    private Boolean activityCompany;

    @Column(name = "reliability_company")
    @Enumerated(EnumType.ORDINAL)
    private Reliability reliabilityCompany;

    @Column(name = "link_to_vk_company")
    private String linkToVkCompany;

    @Column(name = "link_to_the_website_company")
    private String linkToTheWebsiteCompany;

    @Column(name = "status_company")
    @Enumerated(EnumType.STRING)
    private Status statusCompany;

    @Column(name = "ogrn_company")
    private String ogrnCompany;

    @Column(name = "tin_company")
    private String tinCompany;

    @Column(name = "pkp_company")
    private String pkpCompany;

    @Column(name = "okpo_company")
    private String okpoCompany;

    @Column(name = "legal_address_company")
    private String legalAddressCompany;

    @OneToMany(mappedBy = "company", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Products> products = new ArrayList<>();

    @OneToMany(mappedBy = "company", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ContactPerson> contactPerson = new ArrayList<>();
}
