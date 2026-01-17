package com.nubank.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public record Tax(
	@JsonProperty("tax") 
	double tax
) {
	public static Tax zero() {
		return new Tax(0.00);
	}
}
