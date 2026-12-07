package com.yassine.beneficiaryservice.command;

import com.yassine.beneficiaryservice.enums.PersonType;
import com.yassine.beneficiaryservice.event.BeneficiaryCreatedEvent;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.spring.stereotype.Aggregate;

import java.util.UUID;

import static org.axonframework.modelling.command.AggregateLifecycle.apply;

/**
 * @author pc
 **/
@Aggregate
public class BeneficiaryAggregate {

    @AggregateIdentifier
    private UUID id;

    private String firstName;
    private String lastName;
    private String rib;
    private PersonType personType;

    public BeneficiaryAggregate() {
    }

    @CommandHandler
    public BeneficiaryAggregate(CreateBeneficiaryCommand command) {

        validateBeneficiary(command);

        apply(new BeneficiaryCreatedEvent(
                command.getId(),
                command.getFirstName(),
                command.getLastName(),
                command.getRib(),
                command.getPersonType()
        ));
    }

    private void validateBeneficiary(CreateBeneficiaryCommand command) {

        if (command.getId() == null ||
                command.getFirstName() == null || command.getFirstName().isBlank() ||
                command.getLastName() == null || command.getLastName().isBlank() ||
                command.getPersonType() == null) {
            throw new IllegalArgumentException("Invalid beneficiary information");
        }

        if (!validateRib(command.getRib())) {
            throw new IllegalArgumentException("Invalid RIB");
        }
    }

    private boolean validateRib(String rib) {
        // Simulation of an external RIB validation REST service
        return rib != null && rib.matches("\\d{24}")
                && !rib.equals("000000000000000000000000");
    }

    @EventSourcingHandler
    public void on(BeneficiaryCreatedEvent event) {
        this.id = event.getId();
        this.firstName = event.getFirstName();
        this.lastName = event.getLastName();
        this.rib = event.getRib();
        this.personType = event.getPersonType();
    }
}