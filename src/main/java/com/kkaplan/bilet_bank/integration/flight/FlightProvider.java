package com.kkaplan.bilet_bank.integration.flight;

public interface FlightProvider {

	String getProviderName();

	String getEndpoint();

	String getNamespace();

	String providerRequest(String origin, String destination, String departureDate);
}