package com.yassine.beneficiaryservice.controller;

import com.yassine.beneficiaryservice.command.CreateBeneficiaryCommand;
import com.yassine.beneficiaryservice.entity.BeneficiaryEntity;
import com.yassine.beneficiaryservice.enums.PersonType;
import com.yassine.beneficiaryservice.query.GetAllBeneficiariesQuery;
import com.yassine.beneficiaryservice.query.GetBeneficiaryQuery;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

/**
 * @author pc
 **/
@RestController
@RequestMapping("/api/beneficiaries")
@CrossOrigin("*")
public class BeneficiaryController {

    private final CommandGateway commandGateway;
    private final QueryGateway queryGateway;

    public BeneficiaryController(
            CommandGateway commandGateway,
            QueryGateway queryGateway) {
        this.commandGateway = commandGateway;
        this.queryGateway = queryGateway;
    }

    @PostMapping
    public CompletableFuture<UUID> create(
            @RequestBody BeneficiaryRequest request) {

        UUID id = UUID.randomUUID();

        return commandGateway.send(
                new CreateBeneficiaryCommand(
                        id,
                        request.firstName(),
                        request.lastName(),
                        request.rib(),
                        request.personType
                )
        ).thenApply(result -> id);
    }

    @GetMapping
    public CompletableFuture<List<BeneficiaryEntity>> getAll() {

        return queryGateway.query(
                new GetAllBeneficiariesQuery(),
                ResponseTypes.multipleInstancesOf(BeneficiaryEntity.class)
        );
    }

    @GetMapping("/{id}")
    public CompletableFuture<BeneficiaryEntity> getById(
            @PathVariable UUID id) {

        return queryGateway.query(
                new GetBeneficiaryQuery(id),
                ResponseTypes.optionalInstanceOf(BeneficiaryEntity.class)
        ).thenApply(optional ->
                optional.orElseThrow(
                        () -> new RuntimeException("Beneficiary not found")
                )
        );
    }

    public record BeneficiaryRequest(
            String firstName,
            String lastName,
            String rib,
            PersonType personType
    ) {}
}
