package com.yassine.beneficiaryservice.command;

import com.yassine.beneficiaryservice.enums.PersonType;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

import java.util.UUID;

/**
 * @author pc
 **/
public class CreateBeneficiaryCommand {

    private UUID id;
    private String firstName;
    private String lastName;
    private String rib;
    private PersonType personType;

    public CreateBeneficiaryCommand() {
    }

    public CreateBeneficiaryCommand(
            UUID id,
            String firstName,
            String lastName,
            String rib,
            PersonType personType
    ) {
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