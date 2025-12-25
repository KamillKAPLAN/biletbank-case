package com.kkaplan.bilet_bank.model.response.dto;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;

@XmlAccessorType(XmlAccessType.FIELD)
public class AvailabilitySearchResponse {

    @XmlElement(name = "return")
    private FlightReturn returnData;

    // Getter & Setter
    public FlightReturn getReturnData() { return returnData; }
    public void setReturnData(FlightReturn returnData) { this.returnData = returnData; }
}