package com.kkaplan.bilet_bank.config;

import org.apache.cxf.Bus;
import org.apache.cxf.jaxws.EndpointImpl;
import jakarta.xml.ws.Endpoint;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SoapConfig {

	private final Bus bus;

    public SoapConfig(Bus bus) {
        this.bus = bus;
    }

    @Bean
    public Endpoint endpointA() {
        EndpointImpl endpoint = new EndpointImpl(bus, new com.kkaplan.bilet_bank.integration.flight.providerA.SearchService());
        endpoint.publish("/flightproviderA");
        return endpoint;
    }

    @Bean
    public Endpoint endpointB() {
        EndpointImpl endpoint = new EndpointImpl(bus, new com.kkaplan.bilet_bank.integration.flight.providerB.SearchService());
        endpoint.publish("/flightproviderB");
        return endpoint;
    }
}