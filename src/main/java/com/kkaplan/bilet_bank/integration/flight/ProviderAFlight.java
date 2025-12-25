package com.kkaplan.bilet_bank.integration.flight;

import org.springframework.stereotype.Component;

@Component
public class ProviderAFlight implements FlightProvider {

	@Override
	public String getProviderName() {
		return "A";
	}

	@Override
	public String getEndpoint() {
		return "http://localhost:8080/services/flightproviderA";
	}

	@Override
	public String getNamespace() {
		return "http://service.flightprovidera.com/";
	}
	
	@Override
	public String providerRequest(String origin, String destination, String departureDate) {
		StringBuilder sb = new StringBuilder();
		sb.append(String.format(
					"<ser:availabilitySearch>" +
					"  <request>" +	
	                "    <origin>%s</origin>" +
	                "    <destination>%s</destination>" +
	                "    <departureDate>%s</departureDate>" +
	                "  </request>" +
	                "</ser:availabilitySearch>", origin, destination, departureDate)
				);
		return sb.toString();
	}
}