package com.ayushi.service;

import com.ayushi.payload.request.FareRulesRequest;
import com.ayushi.payload.response.FareRulesResponse;

import java.util.List;

public interface FareRulesService {
    FareRulesResponse createFareRules(FareRulesRequest request) throws Exception;
    FareRulesResponse getFareRulesById(Long id) throws Exception;
    FareRulesResponse getFareRulesByFareId(Long fareId);
    List<FareRulesResponse> getFareRulesByAirlineId(Long airlineId);
    FareRulesResponse updateFareRules(Long id, FareRulesRequest request) throws Exception;
    void deleteFareRules(Long id);
}
