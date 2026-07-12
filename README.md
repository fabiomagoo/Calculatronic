# 🧮 Advanced Modular Calculator — Java 25 & SOLID Architecture

[![Java Version](https://shields.io)](https://openjdk.org)
[![Build Tool](https://shields.io)](https://apache.org)
[![License](https://shields.io)](LICENSE)

A high-performance calculator application built using **Java 25**, architected under **Clean Architecture** guidelines, and strictly adhering to all 5 **SOLID** principles. 

The primary objective of this project is to showcase the synergy between robust software engineering design patterns and the cutting-edge capabilities of the modern Java platform (Immutable Data Carriers, Compile-time Exhaustiveness, and Functional Style). Following the **YAGNI** (*You Ain't Gonna Need It*) principle, it relies purely on a fast, decoupled domain engine without heavy third-party framework overhead.

---

## 🚀 Java 25 Features Leveraged

This project bypasses legacy Java boilerplate and implements state-of-the-art platform features:

*   **Module Import Declarations:** Simplified scope management and unified single-statement imports for all essential native modules (`import module java.base;`).
*   **Instance Main Methods:** Eliminates static `public static void main(String[] args)` boilerplate, letting the application's entry point run directly within an instance context.
*   **Flexible Constructor Bodies:** Safe argument validation and dependency injection checking prior to executing `this()` or `super()` constructor chaining.
*   **Pattern Matching for Switch Expressions:** Highly expressive math processing engine relying on runtime type pattern matching.

---

## 🏗️ SOLID Implementation Details

The codebase is fully decoupled to guarantee seamless manutenibilidade and codebase isolation:

*   **S - Single Responsibility Principle (SRP):** Every single class has exactly one reason to change. The mathematical core (`Calculatronic`) only holds state; math logic lives in operations, logging belongs to the infrastructure layer, and final output is handled by a report engine.
*   **O - Open/Closed Principle (OCP):** The calculation engine is closed for modification but open for expansion. New operators can be attached to the domain without changing any preexisting class states.
*   **L - Liskov Substitution Principle (LSP):** The `Division` operation securely fulfills the `Operation` contract, resolving bad states (division by zero) without altering the generic polymorphic execution expected by the system or corrupting current memory.
*   **I - Interface Segregation Principle (ISP):** Logging (`CalculatronicLogger`) and Report generation (`CalculatronicReport`) interfaces are strictly separated. No client is forced to depend on methods they do not call.
*   **D - Dependency Inversion Principle (DIP):** The high-level core engine never relies on low-level infrastructure details (such as standard console prints). Both rely on abstractions (interfaces), making it effortless to redirect outputs to files, databases, or APIs without altering business logic.

---

## 💎 Technical Edge: Sealed Interfaces + Records

Instead of standard object-oriented polymorphism, this system builds on **Immutable Data Carriers and Functional Programming**:

1.  **Imutability:** Operations (`Addition`, `Subtraction`, etc.) act as clean data carriers via `records`. Once allocated, their internal fields cannot be corrupted or mutated.
2.  **Exhaustiveness Checking (Compiler-Safety):** The `Operation` interface seals its valid sub-types via the `permits` clause. This forces the Java compiler to guarantee that the motor's `switch` covers 100% of all permutations. If you append a new operation to the domain, compilation fails instantly until you map its business rule, eliminating human omissions before software hits production.
3.  **The `yield` Keyword:** Explicit, clean data evaluation from multi-line blocks inside modern switch statements.

---

## 📁 Project Structure

```text
src/
├── main/java/
│   └── br.com/fabiomagoo/calculatronic/
│       ├── domain/
│       │   ├── model/
│       │   │   └── Calculatronic.java         # Core Domain Entity / State Engine
│       │   └── operations/
│       │       ├── Operation.java          # Sealed Interface Contract
│       │       ├── Addition.java           # Data Carrier Record
│       │       ├── Subtraction.java        # Data Carrier Record
│       │       └── Division.java           # Data Carrier Record
│       ├── infrastructure/
│       │   ├── logger/
│       │   │   ├── CalculatronicLogger.java   # Logger Abstraction (DIP)
│       │   │   └── ConsoleLogger.java         # Concrete Terminal Logger
│       │   └── report/
│       │       ├── CalculatronicReport.java   # Report Abstraction (ISP)
│       │       └── SimpleReport.java          # Concrete Terminal Formatter
│       └── Main.java                          # Java 25 Clean Entry Point
└── test/java/
    └── br.com/fabiomagoo/calculatronic/
        └── CalculatronicTest.java              # Fluent Testing Suite (@Nested & AssertJ)
```

---

## 🧪 Testing Strategy

The test suite is built on **JUnit 5** and **AssertJ**, focusing on performance and encapsulation:

*   **AssertJ Fluent API:** Replaces standard assertions with a highly expressive, human-readable Domain-Specific Language (DSL) (`assertThat().isEqualTo()`), providing cleaner codebase maintainability and highly descriptive automatic error reports.
*   **JUnit `@Nested` Inner Classes:** Tests are grouped hierarchically by business and architectural behavior rather than a flat list. Using non-static inner classes permits clean, automated lifecycle state reuse (`@BeforeEach`) without copy-pasting code or breaking object encapsulation.
*   **High Performance Manual Stubs:** Following production best practices for domain testing, infrastructure tools (like logging) are mocked using fast, compile-time manual stubs (`MockLogger`). This avoids heavy runtime reflection framework overhead (like Mockito) inside the pure domain layer, ensuring the test suite executes in microseconds.

---

## 🛠️ How to Run the Project (IDE and CLI independent)

### Prerequisites
*   **Java Development Kit (JDK) 25** or higher installed.
*   **Apache Maven** installed.

### Execution Guide via Terminal
Since the project relies on **Maven**, you do not need an IDE to compile or run the application.

1. Clone the repository:
   ```bash
   git clone https://github.com
   cd your-repo-name
   ```

2. Compile and run the automated unit testing suite:
   ```bash
   mvn clean test
   ```

3. Compile and execute the application entry point directly:
   ```bash
   mvn clean compile exec:java -Dexec.mainClass="br.com.fabiomagoo.calculatronic.Main"
   ```

---

## ✉️ Contact

Developed by **Fabio Barreto** — Feel free to reach out, open issues, or submit a pull request!

*   **LinkedIn:** [https://linkedin.com](https://linkedin.com/in/fabio-barreto-b9869690)
*   **Email:** fabiomagoo@gmail.com
