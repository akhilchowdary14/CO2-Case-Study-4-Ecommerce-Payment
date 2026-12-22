# CO2 Case Study 4 – E-Commerce Payment (Contract Testing & Debugging)

This Java project demonstrates the five sections of Case Study 4 from the supplied CO-2 notes.

## Requirements
- JDK 17 or later
- VS Code with Java support (recommended)

## Run
Open this folder in VS Code. In the terminal at the project root, compile and run each question:

```bash
javac -d out src/q1/PaymentContractDemo.java
java -cp out q1.PaymentContractDemo

javac -d out src/q2/PaymentImplementationsDemo.java
java -cp out q2.PaymentImplementationsDemo

javac -d out src/q3/ContractTestingDemo.java
java -cp out q3.ContractTestingDemo

javac -d out src/q4/RuntimeErrorsDemo.java
java -cp out q4.RuntimeErrorsDemo

javac -d out src/q5/DefectiveAndFixedUpiDemo.java
java -cp out q5.DefectiveAndFixedUpiDemo
```

`out/` contains generated `.class` files. It is not required for GitHub; add it to `.gitignore`.

## Folder structure
- `src/q1` – Preconditions, postconditions, invariants and interface contract
- `src/q2` – Credit card, UPI and net-banking implementations
- `src/q3` – Reusable contract-test demonstration (plain Java assertions, no external JUnit dependency)
- `src/q4` – Runtime error and contract violation examples
- `src/q5` – Defective UPI processor and corrected implementation
