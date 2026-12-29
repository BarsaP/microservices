package com.nt.service.impl;

import com.nt.payload.request.AircraftRequest;
import com.nt.payload.response.AircraftResponse;
import com.nt.service.AircraftService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AircraftServiceImpl implements AircraftService {
    @Override
    public AircraftResponse createAircraft(AircraftRequest request, Long ownerId) {
        return null;
    }

    @Override
    public AircraftResponse getById(Long id) {
        return null;
    }

    @Override
    public List<AircraftResponse> listAllAircraftByOwner(Long ownerId) {
        return List.of();
    }

    @Override
    public AircraftResponse updateAircraft(AircraftRequest request, Long ownerId) {
        return null;
    }

    @Override
    public void deleteAircraft(Long id, Long ownerId) {

    }
}
