package com.yassine.transferservice.command;

import com.yassine.transferservice.enums.TransferStatus;
import com.yassine.transferservice.event.TransferCreatedEvent;
import com.yassine.transferservice.event.TransferStatusUpdatedEvent;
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
public class TransferAggregate {

    @AggregateIdentifier
    private UUID id;

    private TransferStatus status;

    public TransferAggregate() {}

    // Creation du virement
    @CommandHandler
    public TransferAggregate(CreateTransferCommand command) {

        if (command.getId() == null ||
                command.getBeneficiaryId() == null ||
                command.getSourceRib() == null ||
                command.getSourceRib().isBlank() ||
                command.getType() == null) {
            throw new IllegalArgumentException("Invalid transfer information");
        }

        if (command.getAmount() <= 100) {
            throw new IllegalArgumentException(
                    "Transfer amount must be greater than 100 DH");
        }

        if (!checkBalance(command.getSourceRib(), command.getAmount())) {
            throw new IllegalArgumentException("Insufficient balance");
        }

        apply(new TransferCreatedEvent(
                command.getId(),
                command.getBeneficiaryId(),
                command.getSourceRib(),
                command.getAmount(),
                command.getDescription(),
                command.getDate(),
                command.getType(),
                TransferStatus.PENDING
        ));
    }

    // Mise à jour du statut
    @CommandHandler
    public void handle(UpdateTransferStatusCommand command) {

        if (status != TransferStatus.PENDING) {
            throw new IllegalArgumentException(
                    "Only PENDING transfers can change status");
        }

        if (command.getStatus() != TransferStatus.EXECUTED &&
                command.getStatus() != TransferStatus.REJECTED &&
                command.getStatus() != TransferStatus.CANCELED) {
            throw new IllegalArgumentException(
                    "Invalid status transition");
        }

        apply(new TransferStatusUpdatedEvent(
                command.getId(),
                command.getStatus()
        ));
    }

    // Simulation du service REST de vérification du solde
    private boolean checkBalance(String sourceRib, double amount) {
        double simulatedBalance = 10000.0;
        return simulatedBalance >= amount;
    }

    @EventSourcingHandler
    public void on(TransferCreatedEvent event) {
        this.id = event.getId();
        this.status = event.getStatus();
    }

    @EventSourcingHandler
    public void on(TransferStatusUpdatedEvent event) {
        this.status = event.getStatus();
    }
}