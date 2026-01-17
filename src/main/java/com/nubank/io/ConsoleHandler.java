package com.nubank.io;

import java.util.List;
import java.util.Scanner;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.nubank.model.Operation;
import com.nubank.model.Tax;
import com.nubank.service.TaxService;

public class ConsoleHandler {
	private final ObjectMapper mapper = new ObjectMapper();
    private final TaxService taxService = new TaxService();
    
	public void start() {
		Scanner scanner = new Scanner(System.in);

		while (scanner.hasNextLine()) {
			String input = scanner.nextLine().trim();
			
			if (input.isEmpty()) {
				continue;				
			}
			
			try {
               List<Operation> operations = mapper.readValue(
                    input, new TypeReference<List<Operation>>() {}
                );

                List<Tax> taxes = taxService.calculate(operations);

                String output = mapper.writeValueAsString(taxes);
                System.out.println(output);

            } catch (Exception e) {
                e.printStackTrace();
            }
		}

		scanner.close();
	}
}
