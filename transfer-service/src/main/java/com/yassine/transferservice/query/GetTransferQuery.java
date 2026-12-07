package com.yassine.transferservice.query;

import java.util.UUID;

/**
 * @author pc
 **/
public class GetTransferQuery {

    private UUID id;

    public GetTransferQuery(UUID id) {
        this.id = id;
    }



    public UUID getId() {
        return id;
    }
}
