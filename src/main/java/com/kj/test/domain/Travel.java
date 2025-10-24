package com.kj.test.domain;

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;

@Data
public class Travel {
	private Long id;
	private String departure;
	private String arrival;
	private String outboundFlight;
	private String returnFlight; 
	
	private LocalDate departureDate;
	private LocalDate returnDate;
	
	private Integer travelerCount;
	private String seatClass;
	private String notes;
	
	private LocalDateTime createdAt;
	private LocalDateTime updatedAt;
}
