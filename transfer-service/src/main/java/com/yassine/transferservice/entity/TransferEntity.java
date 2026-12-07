package com.yassine.transferservice.entity;

import com.yassine.transferservice.enums.TransferStatus;
import com.yassine.transferservice.enums.TransferType;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * @author pc
 **/
@Entity
@Table(name = "transfers")
public class TransferEntity {

    @Id
    private UUID id;

    private UUID beneficiaryId;
    private String sourceRib;
    private double amount;

    private String description;
    private LocalDateTime date;

    @Enumerated(EnumType.STRING)
    private TransferType type;

    @Enumerated(EnumType.STRING)
    private TransferStatus status;

    public TransferEntity() {}

    public TransferEntity(UUID id, UUID beneficiaryId,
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

    public void setStatus(TransferStatus status) {
        this.status = status;
    }
}