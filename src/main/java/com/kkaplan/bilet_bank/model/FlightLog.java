package com.kkaplan.bilet_bank.model;

import java.time.LocalDateTime;

import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "flight_logs", schema = "public")
@Data
public class FlightLog {
    @Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(columnDefinition = "jsonb")
	@JdbcTypeCode(SqlTypes.JSON) // Hibernate 6+ ile JSON desteği
	private String requestPayload;

	@Column(columnDefinition = "jsonb")
	@JdbcTypeCode(SqlTypes.JSON)
	private String responsePayload;

	private Long executionTimeMs;
	private LocalDateTime createdAt = LocalDateTime.now();
}