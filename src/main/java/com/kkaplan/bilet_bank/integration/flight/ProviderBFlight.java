package com.kkaplan.bilet_bank.integration.flight;

import org.springframework.stereotype.Component;

@Component
public class ProviderBFlight implements FlightProvider {

	@Override
	public String getProviderName() {
		return "B";
	}

	@Override
	public String getEndpoint() {
		return "http://localhost:8080/services/flightproviderB";
	}

	@Override
	public String getNamespace() {
		return "http://service.flightproviderb.com/";
	}
	
	@Override
	public String providerRequest(String origin, String destination, String departureDate) {
		StringBuilder sb = new StringBuilder();
		sb.append(String.format(
					"<ser:availabilitySearch>" +
					"  <request>" +	
	                "    <departure>%s</departure>" +
	                "    <arrival>%s</arrival>" +
	                "    <departureDate>%s</departureDate>" +
	                "  </request>" +
	                "</ser:availabilitySearch>", origin, destination, departureDate)
				);
		return sb.toString();
	}
}