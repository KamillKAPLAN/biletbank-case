package com.kkaplan.bilet_bank.model.response.dto;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;

@XmlAccessorType(XmlAccessType.FIELD)
public class SoapBody {

    @XmlElement(name = "ns2:availabilitySearchResponse")
    private AvailabilitySearchResponse response;

    // Getter & Setter
    public AvailabilitySearchResponse getResponse() { return response; }
    public void setResponse(AvailabilitySearchResponse response) { this.response = response; }
}