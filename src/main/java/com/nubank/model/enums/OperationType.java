package com.nubank.model.enums;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.nubank.model.CalculationResult;
import com.nubank.model.Operation;
import com.nubank.model.Wallet;
import com.nubank.service.TaxService;

public enum OperationType {
	@JsonProperty("buy")
	BUY {
		@Override
		public CalculationResult execute(Operation operation, Wallet wallet, TaxService service) {
			return service.processBuy(operation, wallet);
		}
	},

	@JsonProperty("sell")
	SELL {
		@Override
		public CalculationResult execute(Operation operation, Wallet wallet, TaxService service) {
			return service.processSell(operation, wallet);
		}
	};

	public abstract CalculationResult execute(Operation operation, Wallet wallet, TaxService service);
}
