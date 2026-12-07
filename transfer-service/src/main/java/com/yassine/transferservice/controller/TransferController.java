package com.yassine.transferservice.controller;

import com.yassine.transferservice.command.CreateTransferCommand;
import com.yassine.transferservice.command.UpdateTransferStatusCommand;
import com.yassine.transferservice.entity.TransferEntity;
import com.yassine.transferservice.enums.TransferStatus;
import com.yassine.transferservice.enums.TransferType;
import com.yassine.transferservice.query.GetAllTransfersQuery;
import com.yassine.transferservice.query.GetTransferQuery;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * @author pc
 **/
@RestController
@RequestMapping("/api/transfers")
@CrossOrigin("*")
public class TransferController {

    private final CommandGateway commandGateway;
    private final QueryGateway queryGateway;

    public TransferController(
            CommandGateway commandGateway,
            QueryGateway queryGateway) {
        this.commandGateway = commandGateway;
        this.queryGateway = queryGateway;
    }

    // Créer un virement
    @PostMapping
    public CompletableFuture<UUID> create(
            @RequestBody TransferRequest request) {

        UUID id = UUID.randomUUID();

        CreateTransferCommand command = new CreateTransferCommand(
                id,
                request.getBeneficiaryId(),
                request.getSourceRib(),
                request.getAmount(),
                request.getDescription(),
                LocalDateTime.now(),
                request.getType()
        );

        return commandGateway.send(command)
                .thenApply(result -> id);
    }

    // Modifier le statut
    @PutMapping("/{id}/status")
    public CompletableFuture<Void> updateStatus(
            @PathVariable UUID id,
            @RequestParam TransferStatus status) {

        return commandGateway.send(
                new UpdateTransferStatusCommand(id, status)
        );
    }

    // Consulter tous les virements
    @GetMapping
    public CompletableFuture<List<TransferEntity>> getAll() {

        return queryGateway.query(
                new GetAllTransfersQuery(),
                ResponseTypes.multipleInstancesOf(TransferEntity.class)
        );
    }

    // Consulter un virement
    @GetMapping("/{id}")
    public CompletableFuture<TransferEntity> getById(
            @PathVariable UUID id) {

        return queryGateway.query(
                new GetTransferQuery(id),
                ResponseTypes.optionalInstanceOf(TransferEntity.class)
        ).thenApply(optional ->
                optional.orElseThrow(() ->
                        new IllegalArgumentException("Transfer not found"))
        );
    }

    // Classe DTO de la requête
    public static class TransferRequest {

        private UUID beneficiaryId;
        private String sourceRib;
        private double amount;
        private String description;
        private TransferType type;

        public TransferRequest() {}

        public UUID getBeneficiaryId() { return beneficiaryId; }
        public void setBeneficiaryId(UUID beneficiaryId) {
            this.beneficiaryId = beneficiaryId;
        }

        public String getSourceRib() { return sourceRib; }
        public void setSourceRib(String sourceRib) {
            this.sourceRib = sourceRib;
        }

        public double getAmount() { return amount; }
        public void setAmount(double amount) {
            this.amount = amount;
        }

        public String getDescription() { return description; }
        public void setDescription(String description) {
            this.description = description;
        }

        public TransferType getType() { return type; }
        public void setType(TransferType type) {
            this.type = type;
        }
    }
}