package ru.profile.dto;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class ContactPersonResponseDTO {

    private String namePerson;

    private String lastnamePerson;

    private String patronymicPerson;

    private String directionPerson;

    private String phonePerson;
}
