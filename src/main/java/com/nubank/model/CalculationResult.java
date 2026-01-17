package com.nubank.model;

public record CalculationResult(
		Wallet updatedWallet, 
		Tax tax
) {}