# Capital Gains CLI
CLI application, which calculates the tax to be paid on profits from stock market transactions based on specific rules.

## Data Contract
To handle the specific JSON format required by the challenge, the application maps the following fields:

- Input (Operation): Maps operation (type), unit-cost (double), and quantity (int).

 - Output (Tax): Maps the result to a tax field.

## Technical and Architectural Decisions
The project was designed following Clean Code principles and SOLID patterns to ensure maintainability and testability.

### Strategy Pattern with Enums
The OperationType enum was implemented as a Strategy Pattern. Instead of using complex conditional logic (if/else or switch) inside the service, each operation type knows how to execute itself by calling the appropriate method in the TaxService. This makes the code extensible for future operation types (like "DIVIDEND" or "SPLIT") without modifying the core calculation loop.

### Imutability with Java Records
All data models (located in models package) are implemented as Java Records. This ensures that the state of the application is immutable, preventing side effects and making the data flow easier to track.

### Stateless Service Design
The TaxService is designed to be stateless between different simulation lines, like example Case #1 + Case #2. Every time the calculate method is called, it initializes a fresh Wallet. This directly addresses the requirement that independent input lines must not share state.

### Organization
The project is organized into clear packages:

```
capital-gains
├── src
│   ├── main
│   │   └── java
│   │       ├── com.nubank
│   │       │   └── Application.java            # Entry point of the application
│   │       ├── com.nubank.io
│   │       │   └── ConsoleHandler.java         # JSON I/O and CLI management
│   │       ├── com.nubank.model
│   │       │   ├── CalculationResult.java      # Data carrier for calculation outputs
│   │       │   ├── Operation.java              # Input transaction model
│   │       │   ├── OperationResult.java        # Internal profit/loss carrier
│   │       │   ├── Tax.java                    # Tax output model
│   │       │   └── Wallet.java                 # State holder (Average, Quantity, Loss)
│   │       ├── com.nubank.model.enums
│   │       │   └── OperationType.java          # Strategy Pattern implementation
│   │       └── com.nubank.service
│   │           └── TaxService.java             # Core business and financial logic
│   └── test
│       └── java
│           └── com.nubank.service
│               └── TaxServiceTest.java         # JUnit 5 test suite
├── pom.xml                                     # Maven dependencies and build config
└── README.md                                   # Project documentation
```

## Frameworks and Libraries
- Jackson (FasterXML): Used for JSON serialization and deserialization. It was chosen for reducing manual parsing errors and boilerplate code.

- JUnit 5: Used to implement a unit tests suite covering all scenarios provided in the challenge description.

## Build and Run
### Prerequisites
- Java 17+.

- Maven 3.6+.

### Compilation
To compile the project and generate the executable JAR, run:

```bash
mvn clean package
```

### Execution
You can run the application by providing JSON input via standard input:

```bash
# Interactive mode
java -jar target/capital-gains-0.0.1-SNAPSHOT.jar

# Or by piping a file
java -jar target/capital-gains-0.0.1-SNAPSHOT.jar < input.txt
```

## Unit Tests
The test suite covers weighted average updates, tax exemptions for volumes under 20k, and loss deduction from future profits.

```bash
mvn test
```