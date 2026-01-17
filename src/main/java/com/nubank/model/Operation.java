package com.nubank.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.nubank.model.enums.OperationType;

public record Operation(
	@JsonProperty("operation") 
	OperationType type,

	@JsonProperty("unit-cost") 
	double unitCost,

	@JsonProperty("quantity") 
	int quantity
) { }