package com.yassine.transferservice.command;

import com.yassine.transferservice.enums.TransferType;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * @author pc
 **/
public class CreateTransferCommand {

    @TargetAggregateIdentifier
    private UUID id;

    private UUID beneficiaryId;
    private String sourceRib;
    private double amount;
    private String description;
    private LocalDateTime date;
    private TransferType type;

    public CreateTransferCommand(UUID id, UUID beneficiaryId,
                                 String sourceRib, double amount, String description,
                                 LocalDateTime date, TransferType type) {

        this.id = id;
        this.beneficiaryId = beneficiaryId;
        this.sourceRib = sourceRib;
        this.amount = amount;
        this.description = description;
        this.date = date;
        this.type = type;
    }

    public UUID getId() { return id; }
    public UUID getBeneficiaryId() { return beneficiaryId; }
    public String getSourceRib() { return sourceRib; }
    public double getAmount() { return amount; }
    public String getDescription() { return description; }
    public LocalDateTime getDate() { return date; }
    public TransferType getType() { return type; }
}