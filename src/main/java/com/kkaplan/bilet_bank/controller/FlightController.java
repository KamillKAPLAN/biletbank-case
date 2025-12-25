package com.kkaplan.bilet_bank.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.kkaplan.bilet_bank.model.FlightSearchRequest;
import com.kkaplan.bilet_bank.model.FlightSearchResponse;
import com.kkaplan.bilet_bank.service.FlightService;

@RestController
@RequestMapping("/api/flights")
public class FlightController {

	private FlightService flightService;

	public FlightController(FlightService flightService) {
		this.flightService = flightService;
	}

	@GetMapping(path = "/search")
	public ResponseEntity<FlightSearchResponse> getSearchList( @RequestBody FlightSearchRequest searchRequest) throws JsonProcessingException {
	    return ResponseEntity.ok(flightService.getSearchList(searchRequest));
	}

	@GetMapping(path = "/search/cheapest")
	public ResponseEntity<FlightSearchResponse> getSearchCheapestList( @RequestBody FlightSearchRequest searchRequest) throws JsonProcessingException {
		return ResponseEntity.ok(flightService.getSearchCheapest(searchRequest));
	}
}
