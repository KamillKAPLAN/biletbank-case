package com.kkaplan.bilet_bank.model;

public record FlightSearchRequest(
		String origin,
		String destination,
		String departuredatetime) {
	
}