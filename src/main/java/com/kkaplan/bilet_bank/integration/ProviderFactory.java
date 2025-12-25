package com.kkaplan.bilet_bank.integration;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.kkaplan.bilet_bank.integration.flight.FlightProvider;

@Component
public class ProviderFactory {

	private final Map<String, FlightProvider> providers;

	public ProviderFactory(List<FlightProvider> providers) {
		this.providers = providers.stream().collect(Collectors.toMap(FlightProvider::getProviderName, p -> p));
	}
	
	public FlightProvider getProvider(String name) {
        return providers.get(name);
    }

    public Collection<FlightProvider> getAllProviders() {
        return providers.values();
    }
}
