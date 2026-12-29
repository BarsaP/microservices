package com.nt.service;

import com.nt.payload.request.AircraftRequest;
import com.nt.payload.response.AircraftResponse;

import java.util.List;

public interface AircraftService {

    AircraftResponse createAircraft(AircraftRequest request, Long ownerId);
    AircraftResponse getById(Long id);
    List<AircraftResponse> listAllAircraftByOwner(Long ownerId);
    AircraftResponse updateAircraft(AircraftRequest request, Long ownerId);
    void deleteAircraft(Long id, Long ownerId);

}
