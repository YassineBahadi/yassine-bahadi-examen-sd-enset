package com.yassine.transferservice.event;

import com.yassine.transferservice.enums.TransferStatus;

import java.util.UUID;

/**
 * @author pc
 **/
public class TransferStatusUpdatedEvent {

    private UUID id;
    private TransferStatus status;

    public TransferStatusUpdatedEvent() {}

    public TransferStatusUpdatedEvent(UUID id, TransferStatus status) {
        this.id = id;
        this.status = status;
    }

    public UUID getId() { return id; }
    public TransferStatus getStatus() { return status; }
}
