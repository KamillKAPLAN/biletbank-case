package com.kkaplan.bilet_bank.model;

public record FlightGroupKey(
	    String flightNo,
	    String origin,
	    String destination,
	    String departuredatetime,
	    String arrivaldatetime) {

	public FlightGroupKey(
			String flightNo, 
			String origin, 
			String destination, 
			String departuredatetime,
			String arrivaldatetime) {
		this.flightNo = flightNo;
		this.origin = origin;
		this.destination = destination;
		this.departuredatetime = departuredatetime;
		this.arrivaldatetime = arrivaldatetime;
		// TODO Auto-generated constructor stub
	}
}