package com.nt.mapper;

import com.nt.model.Aircraft;
import com.nt.model.Airline;
import com.nt.payload.request.AircraftRequest;
public class AircraftMapper {

    public static Aircraft toEntity(AircraftRequest request, Airline airline){
        if(request == null){return null;}

        return Aircraft.builder()
                .code(request.getCode())
                .model(request.getModel())
                .manufacturer(request.getManufacture())
                .seatingCapacity(request.getSeatingCapacity())
                .economySeats(request.getEconomySeats())
                .premiumEconomySeats()
                .build();
    }
}
