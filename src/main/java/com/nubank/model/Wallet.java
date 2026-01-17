package com.nubank.model;

public record Wallet(
		int totalQuantity,
	    double weightedAverage,
	    double accumulatedLoss
) {
	public static Wallet empty() {
        return new Wallet(0, 0.0, 0.0);
    }
}
