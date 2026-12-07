package com.yassine.beneficiaryservice.handler;

import com.yassine.beneficiaryservice.entity.BeneficiaryEntity;
import com.yassine.beneficiaryservice.entity.BeneficiaryRepository;
import com.yassine.beneficiaryservice.event.BeneficiaryCreatedEvent;
import com.yassine.beneficiaryservice.query.GetAllBeneficiariesQuery;
import com.yassine.beneficiaryservice.query.GetBeneficiaryQuery;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

/**
 * @author pc
 **/
@Component
public class BeneficiaryQueryHandler {

    private final BeneficiaryRepository repository;

    public BeneficiaryQueryHandler(BeneficiaryRepository repository) {
        this.repository = repository;
    }

    @EventHandler
    public void on(BeneficiaryCreatedEvent event) {

        BeneficiaryEntity beneficiary = new BeneficiaryEntity(
                event.getId(),
                event.getFirstName(),
                event.getLastName(),
                event.getRib(),
                event.getPersonType()
        );

        repository.save(beneficiary);
    }

    @QueryHandler
    public List<BeneficiaryEntity> handle(GetAllBeneficiariesQuery query) {
        return repository.findAll();
    }

    @QueryHandler
    public Optional<BeneficiaryEntity> handle(GetBeneficiaryQuery query) {
        return repository.findById(query.id());
    }
}