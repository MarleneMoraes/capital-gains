package com.nubank.service;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.nubank.model.Operation;
import com.nubank.model.Tax;
import com.nubank.model.enums.OperationType;

class TaxServiceTest {
	private TaxService taxService;

	@BeforeEach
	void setUp() {
		taxService = new TaxService();
	}

	@Test
	void Case1() {
		List<Operation> operations = List.of(
				new Operation(OperationType.BUY, 10.00, 100),
				new Operation(OperationType.SELL, 15.00, 50), 
				new Operation(OperationType.BUY, 15.00, 50)
		);

		assertTaxes(taxService.calculate(operations), 
				List.of(0.0, 0.0, 0.0));
	}
	
	@Test
	void Case2() {
		List<Operation> operations = List.of(
				new Operation(OperationType.BUY, 10.00, 10000),
				new Operation(OperationType.SELL, 20.00, 5000), 
				new Operation(OperationType.SELL, 5.00, 5000)
		);

		assertTaxes(taxService.calculate(operations), 
				List.of(0.0, 10000.0, 0.0));
	}
	
	@Test
	void Case1Plus2() {
		List<Operation> operationsCase1 = List.of(
				new Operation(OperationType.BUY, 10.00, 100),
				new Operation(OperationType.SELL, 15.00, 50), 
				new Operation(OperationType.BUY, 15.00, 50)
		);
		
		List<Operation> operationsCase2 = List.of(
				new Operation(OperationType.BUY, 10.00, 10000),
				new Operation(OperationType.SELL, 20.00, 5000), 
				new Operation(OperationType.SELL, 5.00, 5000)
		);

		assertTaxes(taxService.calculate(operationsCase1), 
				List.of(0.0, 0.0, 0.0));
		assertTaxes(taxService.calculate(operationsCase2), 
				List.of(0.0, 10000.0, 0.0));
	}
	
	@Test
	void Case3() {
		List<Operation> operations = List.of(
				new Operation(OperationType.BUY, 10.00, 10000),
				new Operation(OperationType.SELL, 5.00, 5000), 
				new Operation(OperationType.SELL, 20.00, 3000)
		);

		assertTaxes(taxService.calculate(operations), 
				List.of(0.0, 0.0, 1000.0));
	}
	
	@Test
	void Case4() {
		List<Operation> operations = List.of(
				new Operation(OperationType.BUY, 10.00, 10000),
				new Operation(OperationType.BUY, 25.00, 5000), 
				new Operation(OperationType.SELL, 15.00, 10000)
		);

		assertTaxes(taxService.calculate(operations), 
				List.of(0.0, 0.0, 0.0));
	}
	
	@Test
	void Case5() {
		List<Operation> operations = List.of(
				new Operation(OperationType.BUY, 10.00, 10000),
				new Operation(OperationType.BUY, 25.00, 5000), 
				new Operation(OperationType.SELL, 15.00, 10000),
				new Operation(OperationType.SELL, 25.00, 5000)
		);

		assertTaxes(taxService.calculate(operations), 
				List.of(0.0, 0.0, 0.0, 10000.0));
	}
	
	@Test
	void Case6() {
		List<Operation> operations = List.of(
				new Operation(OperationType.BUY, 10.00, 10000),
				new Operation(OperationType.SELL, 2.00, 5000), 
				new Operation(OperationType.SELL, 20.00, 2000),
				new Operation(OperationType.SELL, 20.00, 2000), 
				new Operation(OperationType.SELL, 25.00, 1000)
		);

		assertTaxes(taxService.calculate(operations), 
				List.of(0.0, 0.0, 0.0, 0.0, 3000.0));
	}
	
	@Test
	void Case7() {
		List<Operation> operations = List.of(
				new Operation(OperationType.BUY, 10.00, 10000),
				new Operation(OperationType.SELL, 2.00, 5000), 
				new Operation(OperationType.SELL, 20.00, 2000),
				new Operation(OperationType.SELL, 20.00, 2000),
				new Operation(OperationType.SELL, 25.00, 1000), 
				new Operation(OperationType.BUY, 20.00, 10000),
				new Operation(OperationType.SELL, 15.00, 5000),
				new Operation(OperationType.SELL, 30.00, 4350), 
				new Operation(OperationType.SELL, 30.00, 650)
		);

		assertTaxes(taxService.calculate(operations), 
				List.of(0.0, 0.0, 0.0, 0.0, 3000.0, 0.0, 0.0, 3700.0, 0.0));
	}
	
	@Test
	void Case8() {
		List<Operation> operations = List.of(
				new Operation(OperationType.BUY, 10.00, 10000),
				new Operation(OperationType.SELL, 50.00, 10000),
				new Operation(OperationType.BUY, 20.00, 10000),
				new Operation(OperationType.SELL, 50.00, 10000)
		);

		assertTaxes(taxService.calculate(operations), 
				List.of(0.0, 80000.0, 0.0, 60000.0));
	}
	
	@Test
	void Case9() {
		List<Operation> operations = List.of(
				new Operation(OperationType.BUY, 5000.00, 10),
				new Operation(OperationType.SELL, 4000.00, 5), 
				new Operation(OperationType.BUY, 15000.00, 5),
				new Operation(OperationType.BUY, 4000.00, 2),
				new Operation(OperationType.BUY, 23000.00, 2), 
				new Operation(OperationType.SELL, 20000.00, 1),
				new Operation(OperationType.SELL, 12000.00, 10), 
				new Operation(OperationType.SELL, 15000.00, 3)
		);

		assertTaxes(taxService.calculate(operations), 
				List.of(0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 1000.0, 2400.0));
	}

	private void assertTaxes(List<Tax> actual, List<Double> expected) {
        assertEquals(expected.size(), actual.size(), 
        		"The number of tax results is different than expected.");
        
        for (int i = 0; i < expected.size(); i++) {
            assertEquals(expected.get(i), actual.get(i).tax(), 
                "Tax mismatch at operation index " + i);
        }
    }
}
