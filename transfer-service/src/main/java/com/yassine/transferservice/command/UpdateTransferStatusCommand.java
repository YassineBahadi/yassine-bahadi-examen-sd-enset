package com.yassine.transferservice.command;

import com.yassine.transferservice.enums.TransferStatus;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

import java.util.UUID;

/**
 * @author pc
 **/
public class UpdateTransferStatusCommand {

    @TargetAggregateIdentifier
    private UUID id;

    private TransferStatus status;

    public UpdateTransferStatusCommand(UUID id, TransferStatus status) {
        this.id = id;
        this.status = status;
    }

    public UUID getId() { return id; }
    public TransferStatus getStatus() { return status; }
}