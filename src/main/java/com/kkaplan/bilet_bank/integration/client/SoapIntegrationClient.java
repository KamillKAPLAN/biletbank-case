package com.kkaplan.bilet_bank.integration.client;

import java.io.StringReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CompletableFuture;

import javax.xml.stream.XMLInputFactory;
import javax.xml.stream.XMLStreamReader;

import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;

import com.kkaplan.bilet_bank.integration.flight.FlightProvider;
import com.kkaplan.bilet_bank.model.FlightSearchRequest;
import com.kkaplan.bilet_bank.model.response.SoapEnvelope;
import com.kkaplan.bilet_bank.model.response.dto.FlightOption;
import com.kkaplan.bilet_bank.utils.WebClientUtil;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.Unmarshaller;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class SoapIntegrationClient {
	
	private final WebClientUtil webClient;

	public SoapIntegrationClient(WebClientUtil webClient) {
		this.webClient = webClient;
	}
	
	public CompletableFuture<List<FlightOption>> fetch(FlightProvider provider, FlightSearchRequest searchRequest) {
	    String envelope = buildEnvelope(
	        provider.getNamespace(), 
	        provider.providerRequest(searchRequest.origin(), searchRequest.destination(), searchRequest.departuredatetime().toString())
	        /* provider.providerRequest(searchRequest.origin(), "IST", "COV", "2025-12-25T22:10:00") */
	    );

	    return webClient.postAsync(
	    			provider.getEndpoint(), 
	    			envelope, 
	    			MediaType.TEXT_XML, 
	    			this::parseXml
	    		)
	    		.thenApply(options -> {
	                options.forEach(option -> option.setProviderName(provider.getProviderName()));
	                return options;
	            })
	            .exceptionally(ex -> {
	                log.error("Provider çağrısı sırasında hata oluştu. Provider: {}, Hata: {}", 
                            provider.getEndpoint(), ex.getMessage(), ex);
	                return Collections.emptyList();
	            });
	}
	
	private List<FlightOption> parseXml(String xmlContent) {
		try {
    		JAXBContext context = JAXBContext.newInstance(SoapEnvelope.class);
            Unmarshaller unmarshaller = context.createUnmarshaller();

            XMLInputFactory xif = XMLInputFactory.newFactory();
            xif.setProperty(XMLInputFactory.IS_NAMESPACE_AWARE, false);

            XMLStreamReader xsr = xif.createXMLStreamReader(new StringReader(xmlContent));
            SoapEnvelope envelope = (SoapEnvelope) unmarshaller.unmarshal(xsr);
            
            if (envelope == null && envelope.getBody() == null && envelope.getBody().getResponse() == null) {
                return new ArrayList<>();
            }
            return envelope.getBody().getResponse().getReturnData().getFlightOptions();
    	} catch (Exception ex) {
            // Log: XML Parse hatası
            return new ArrayList<>();
        }
    }
	
	private String buildEnvelope(String namespace, String bodyContent) {
        return "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" xmlns:ser=\"" + namespace + "\">" +
               "  <soapenv:Header/>" +
               "  <soapenv:Body>" +
               		    bodyContent +
               "  </soapenv:Body>" +
               "</soapenv:Envelope>";
    }
}
