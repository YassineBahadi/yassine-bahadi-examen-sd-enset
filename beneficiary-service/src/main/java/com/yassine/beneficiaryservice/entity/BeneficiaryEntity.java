package com.yassine.beneficiaryservice.entity;

import com.yassine.beneficiaryservice.enums.PersonType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.util.UUID;

/**
 * @author pc
 **/
@Entity
@Table(name = "beneficiaries")
public class BeneficiaryEntity {

    @Id
    private UUID id;

    private String firstName;
    private String lastName;
    private String rib;

    private PersonType personType;

    public BeneficiaryEntity() {
    }

    public BeneficiaryEntity(UUID id, String firstName,
                             String lastName, String rib,
                             PersonType personType) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.rib = rib;
        this.personType = personType;
    }

    public UUID getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getRib() {
        return rib;
    }

    public PersonType getPersonType() {
        return personType;
    }
}
