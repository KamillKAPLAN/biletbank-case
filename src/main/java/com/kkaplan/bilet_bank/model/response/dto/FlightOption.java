package com.kkaplan.bilet_bank.model.response.dto;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonAlias;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;

@XmlAccessorType(XmlAccessType.FIELD)
public class FlightOption implements Serializable {

	private static final long serialVersionUID = 1L;
	
	private String providerName; /* "ProviderA" veya "ProviderB" */
	@JsonAlias({ "flightNo", "flightNumber" })
	private String flightNo;
	@JsonAlias({ "origin", "departure" })
	private String origin;
	@JsonAlias({ "destination", "arrival" })
	private String destination;
	private String departuredatetime;
	private String arrivaldatetime;
	private Double price;

	// Getters & Setters
	public String getProviderName() {
		return providerName;
	}

	public void setProviderName(String providerName) {
		this.providerName = providerName;
	}

	public String getFlightNo() {
		return flightNo;
	}

	public void setFlightNo(String flightNo) {
		this.flightNo = flightNo;
	}

	@XmlElement(name = "flightNumber")
	public void setFlightNumber(String flightNumber) {
		this.flightNo = flightNumber;
	}

	public String getOrigin() {
		return origin;
	}

	public void setOrigin(String origin) {
		this.origin = origin;
	}

	@XmlElement(name = "departure")
	public void setDeparture(String departure) {
		this.origin = departure;
	}

	public String getDestination() {
		return destination;
	}

	public void setDestination(String destination) {
		this.destination = destination;
	}

	@XmlElement(name = "arrival")
	public void setArrival(String arrival) {
		this.destination = arrival;
	}

	public String getDeparturedatetime() {
		return departuredatetime;
	}

	public void setDeparturedatetime(String departuredatetime) {
		this.departuredatetime = departuredatetime;
	}

	public String getArrivaldatetime() {
		return arrivaldatetime;
	}

	public void setArrivaldatetime(String arrivaldatetime) {
		this.arrivaldatetime = arrivaldatetime;
	}

	public Double getPrice() {
		return price;
	}

	public void setPrice(Double price) {
		this.price = price;
	}
}