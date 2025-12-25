package com.kkaplan.bilet_bank.model;

import java.util.List;

import com.kkaplan.bilet_bank.model.response.dto.FlightOption;

public record FlightSearchResponse(List<FlightOption> flightOptions) {
	
}