package com.kkaplan.bilet_bank.model.response.dto;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;

@XmlAccessorType(XmlAccessType.FIELD)
public class FlightReturn {

    private boolean hasError;
    
    @XmlElement(name = "flightOptions")
    @JsonProperty("flights")
    private List<FlightOption> flightOptions;

    // Getters & Setters
    public boolean isHasError() { return hasError; }
    public void setHasError(boolean hasError) { this.hasError = hasError; }
    public List<FlightOption> getFlightOptions() { return flightOptions; }
    public void setFlightOptions(List<FlightOption> flightOptions) { this.flightOptions = flightOptions; }
}