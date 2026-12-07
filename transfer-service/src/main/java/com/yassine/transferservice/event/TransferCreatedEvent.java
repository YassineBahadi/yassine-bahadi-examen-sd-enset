package com.yassine.transferservice.event;

import com.yassine.transferservice.enums.TransferStatus;
import com.yassine.transferservice.enums.TransferType;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * @author pc
 **/
public class TransferCreatedEvent {

    private UUID id;
    private UUID beneficiaryId;
    private String sourceRib;
    private double amount;
    private String description;
    private LocalDateTime date;
    private TransferType type;
    private TransferStatus status;

    public TransferCreatedEvent() {}

    public TransferCreatedEvent(UUID id, UUID beneficiaryId,
                                String sourceRib, double amount, String description,
                                LocalDateTime date, TransferType type,
                                TransferStatus status) {

        this.id = id;
        this.beneficiaryId = beneficiaryId;
        this.sourceRib = sourceRib;
        this.amount = amount;
        this.description = description;
        this.date = date;
        this.type = type;
        this.status = status;
    }

    public UUID getId() { return id; }
    public UUID getBeneficiaryId() { return beneficiaryId; }
    public String getSourceRib() { return sourceRib; }
    public double getAmount() { return amount; }
    public String getDescription() { return description; }
    public LocalDateTime getDate() { return date; }
    public TransferType getType() { return type; }
    public TransferStatus getStatus() { return status; }
}