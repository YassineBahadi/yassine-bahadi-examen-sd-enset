package com.yassine.beneficiaryservice.entity;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

/**
 * @author pc
 **/
public interface BeneficiaryRepository
        extends JpaRepository<BeneficiaryEntity, UUID> {
}