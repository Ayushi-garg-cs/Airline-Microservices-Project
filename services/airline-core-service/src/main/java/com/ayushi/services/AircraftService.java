package com.ayushi.services;

import com.ayushi.payload.request.AircraftRequest;
import com.ayushi.payload.response.AircraftResponse;

import java.util.List;

public interface AircraftService {

    AircraftResponse getAircraftById(Long id) throws Exception;
    List<AircraftResponse> listAllAircraftsByOwner(Long ownerId);
    AircraftResponse createAircraft(AircraftRequest request, Long ownerId) throws Exception;
    AircraftResponse updateAircraft(Long id, AircraftRequest request, Long ownerId) throws Exception;
    void deleteAircraft(Long id) throws Exception;
}