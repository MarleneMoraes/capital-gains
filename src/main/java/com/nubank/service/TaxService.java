package com.nubank.service;

import java.util.ArrayList;
import java.util.List;

import com.nubank.model.CalculationResult;
import com.nubank.model.Operation;
import com.nubank.model.OperationResult;
import com.nubank.model.Tax;
import com.nubank.model.Wallet;

public class TaxService {

	private final double TAX_PERCENT = 0.20;
	private final double FREE_TAX_LIMIT_VALUE = 20000.00;

	public List<Tax> calculate(List<Operation> operations) {
		List<Tax> results = new ArrayList<>();
		Wallet wallet = Wallet.empty();

		for (Operation operation : operations) {
			CalculationResult result = operation.type().execute(operation, wallet, this);

			wallet = result.updatedWallet();
			results.add(result.tax());
		}

		return results;

	}

	public CalculationResult processBuy(Operation operation, Wallet wallet) {
		int newTotalQuantity = wallet.totalQuantity() + operation.quantity();

		double newWeightedAverage = ((wallet.totalQuantity() * wallet.weightedAverage())
				+ (operation.quantity() * operation.unitCost())) / newTotalQuantity;

		return new CalculationResult(new Wallet(newTotalQuantity, newWeightedAverage, wallet.accumulatedLoss()),
				Tax.zero());
	}

	public CalculationResult processSell(Operation operation, Wallet wallet) {
		OperationResult result = calculateProfitAndLoss(operation, wallet);

		double taxAmount = 0;
		double newAccumulatedLoss = wallet.accumulatedLoss();

		if (result.loss() > 0) {
			newAccumulatedLoss += result.loss();
		} else if ((operation.quantity() * operation.unitCost()) > FREE_TAX_LIMIT_VALUE) {
			double profitLossDifference = result.profit() - newAccumulatedLoss;

			if (profitLossDifference > 0) {
				taxAmount = profitLossDifference * TAX_PERCENT;
				newAccumulatedLoss = 0;
			} else {
				newAccumulatedLoss = Math.abs(profitLossDifference);
			}

		}

		Wallet nextWallet = new Wallet(wallet.totalQuantity() - operation.quantity(), 
										wallet.weightedAverage(),
										newAccumulatedLoss);

		return new CalculationResult(nextWallet, new Tax(taxAmount));
	}

	private OperationResult calculateProfitAndLoss(Operation operation, Wallet wallet) {
		double difference = (operation.unitCost() - wallet.weightedAverage()) * operation.quantity();

		return new OperationResult(Math.max(0, difference), Math.max(0, -difference));
	}

}
