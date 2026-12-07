package com.yassine.transferservice.entity;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

/**
 * @author pc
 **/
public interface TransferRepository
        extends JpaRepository<TransferEntity, UUID> {
}
