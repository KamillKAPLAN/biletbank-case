package com.kkaplan.bilet_bank.service;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.kkaplan.bilet_bank.integration.ProviderFactory;
import com.kkaplan.bilet_bank.integration.client.SoapIntegrationClient;
import com.kkaplan.bilet_bank.model.FlightGroupKey;
import com.kkaplan.bilet_bank.model.FlightLog;
import com.kkaplan.bilet_bank.model.FlightSearchRequest;
import com.kkaplan.bilet_bank.model.FlightSearchResponse;
import com.kkaplan.bilet_bank.model.response.dto.FlightOption;
import com.kkaplan.bilet_bank.repository.FlightLogRepository;

@Service
public class FlightService {

	long startTime = System.currentTimeMillis();
	
	private final ProviderFactory providerFactory;
	private final SoapIntegrationClient soapClient;
	private FlightLogRepository logRepository;

	public FlightService(ProviderFactory providerFactory, SoapIntegrationClient soapClient, FlightLogRepository logRepository) {
		this.providerFactory = providerFactory;
		this.soapClient = soapClient;
		this.logRepository = logRepository;
	}
	
	public FlightSearchResponse getSearchList(FlightSearchRequest searchRequest) {
		List<FlightOption> flights = providerFactory.getAllProviders().stream()
				.map(provider -> soapClient.fetch(provider, searchRequest))
				.toList()
				.stream()
				.map(CompletableFuture::join)
				.flatMap(List::stream)
				.toList();
		
		saveFlightLog(searchRequest, flights);
		
		return new FlightSearchResponse(flights);
	}
	
	public FlightSearchResponse getSearchCheapest(FlightSearchRequest searchRequest) {
		/* 'this' yerine 'self' kullanarak Redis cache'ini tetikliyoruz */
		List<FlightOption> flights = getSearchList(searchRequest).flightOptions().stream()
				.collect(Collectors.groupingBy(
				        f -> new FlightGroupKey(
				            f.getFlightNo(),
				            f.getOrigin(),
				            f.getDestination(),
				            f.getDeparturedatetime(),
				            f.getArrivaldatetime()
				        ),
				        Collectors.collectingAndThen(
				            Collectors.minBy(Comparator.comparingDouble(FlightOption::getPrice)),
				            opt -> opt.orElseThrow() // get() yerine orElseThrow() daha moderndir
				        )
				    ))
				    .values()
				    .stream()
				    .toList();
		
		saveFlightLog(searchRequest, flights);
		
		return new FlightSearchResponse(flights);
	}
	
	private void saveFlightLog(FlightSearchRequest searchRequest, List<FlightOption> flights) {
		FlightLog log = new FlightLog();

		log.setRequestPayload(convertObjectToJsonString(searchRequest));
		log.setResponsePayload(convertObjectToJsonString(flights));
		long executionTime = System.currentTimeMillis() - startTime;
		log.setExecutionTimeMs(executionTime);
		log.setCreatedAt(LocalDateTime.now());

		logRepository.save(log);
	}
	
	private String convertObjectToJsonString(Object obj) {
	    if (obj == null) return null;
	    try {
	        ObjectMapper mapper = new ObjectMapper();
	        // Nesnenin içindeki tarihleri düzgün formatlamak için:
	        mapper.findAndRegisterModules(); 
	        return mapper.writeValueAsString(obj);
	    } catch (Exception e) {
	        return "{\"error\": \"Dönüştürülemedi\"}";
	    }
	}
}
