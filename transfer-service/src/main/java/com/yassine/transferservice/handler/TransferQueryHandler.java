package com.yassine.transferservice.handler;

import com.yassine.transferservice.entity.TransferEntity;
import com.yassine.transferservice.entity.TransferRepository;
import com.yassine.transferservice.event.TransferCreatedEvent;
import com.yassine.transferservice.event.TransferStatusUpdatedEvent;
import com.yassine.transferservice.query.GetAllTransfersQuery;
import com.yassine.transferservice.query.GetTransferQuery;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

/**
 * @author pc
 **/
@Component
public class TransferQueryHandler {

    private final TransferRepository repository;

    public TransferQueryHandler(TransferRepository repository) {
        this.repository = repository;
    }

    @EventHandler
    public void on(TransferCreatedEvent event) {

        TransferEntity transfer = new TransferEntity(
                event.getId(),
                event.getBeneficiaryId(),
                event.getSourceRib(),
                event.getAmount(),
                event.getDescription(),
                event.getDate(),
                event.getType(),
                event.getStatus()
        );

        repository.save(transfer);
    }

    @EventHandler
    public void on(TransferStatusUpdatedEvent event) {

        TransferEntity transfer = repository.findById(event.getId())
                .orElseThrow(() ->
                        new IllegalArgumentException("Transfer not found"));

        transfer.setStatus(event.getStatus());
        repository.save(transfer);
    }

    @QueryHandler
    public List<TransferEntity> handle(GetAllTransfersQuery query) {
        return repository.findAll();
    }

    @QueryHandler
    public Optional<TransferEntity> handle(GetTransferQuery query) {
        return repository.findById(query.getId());
    }
}
