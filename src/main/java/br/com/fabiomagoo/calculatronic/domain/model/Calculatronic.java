package br.com.fabiomagoo.calculatronic.domain.model;

import module java.base;
import br.com.fabiomagoo.calculatronic.domain.operations.Division;
import br.com.fabiomagoo.calculatronic.domain.operations.Operation;
import br.com.fabiomagoo.calculatronic.domain.operations.Subtraction;
import br.com.fabiomagoo.calculatronic.domain.operations.Addiction;
import br.com.fabiomagoo.calculatronic.structure.logger.CalculatronicLogger;

/**
 * <p><b>Core Domain Entity & State Engine</b></p>
 *
 * <p><b>Architecture Rationale:</b> A stateful class managing the aggregate memory through an isolated
 * execution pipeline. It acts as the business core of the application.</p>
 *
 * <p><b>SOLID Design:</b>
 * <ul>
 *   <li><b>Single Responsibility Principle (SRP):</b> Cares exclusively about keeping track of the numerical
 *   memory state and delegating operations. It contains no console, formatting, or storage dependencies.</li>
 * </ul>
 * </p>
 */
public class Calculatronic {
    private double memory;
    private final CalculatronicLogger logger;

    /**
     * Constructs a new Calculator instance using secure structural verification.
     *
     * <p><b>SOLID & Java Design:</b>
     * <ul>
     *   <li><b>Java 25 Feature (Flexible Constructor Bodies - JEP 513):</b> Allows defensive validation statements
     *   to execute <i>prior</i> to field or upstream constructor evaluations, reinforcing the Fail-Fast paradigm.</li>
     *   <li><b>Dependency Inversion Principle (DIP):</b> Avoids hardcoded logger instantiations by accepting the
     *   {@link CalculatronicLogger} abstraction, decoupling the domain from infrastructure IO implementations.</li>
     * </ul>
     * </p>
     *
     * @param memory The baseline memory value to start computations with.
     * @param logger The decoupled telemetry logger abstraction.
     * @throws NullPointerException if the provided logger implementation is null.
     */
    public Calculatronic(double memory,  CalculatronicLogger logger) {
        Objects.requireNonNull(logger, "Logger cannot be null");
        this.memory = memory;
        this.logger = logger;
    }

    /**
     * Executes an operations strategy and processes state updates inside a centralized functional block.
     *
     * <p><b>SOLID & Java Design:</b>
     * <ul>
     *   <li><b>Java Feature (Pattern Matching for Switch):</b> Avoids verbose legacy {@code if-else} structures
     *   or manual typecasting by automatically extracting and desructuring record properties at runtime.</li>
     *   <li><b>Java Feature (The {@code yield} keyword):</b> Deployed in the {@link Division} branch to return
     *   data cleanly out of multi-line blocks, bypassing legacy fall-through bugs associated with {@code break}.</li>
     *   <li><b>Liskov Substitution Principle (LSP):</b> The division branch throws a standard {@link ArithmeticException}
     *   on zero bounds without mutating memory or breaking generic execution flows, fulfilling predictable behaviors.</li>
     * </ul>
     * </p>
     *
     * @param operation The immutable data payload containing the computation command.
     * @throws ArithmeticException if a division by zero operation is dispatched.
     */
    public void execute(Operation operation) {
        var valorAnterior = this.memory;

        //Pattern Matching + Switch Expression with exaustivity control
        this.memory = switch (operation){
            case Addiction s -> this.memory + s.valor();
            case Subtraction s -> this.memory - s.valor();
            case Division d -> {
                if(d.valor() == 0){
                    throw new ArithmeticException("Critical Error: impossible division by zero");
                }
                yield this.memory / d.valor();
            }
        };

        logger.log(String.format("Success: %.2f -> %.2f", valorAnterior, this.memory));

    }

    /**
     * Exposes the current accumulated computation state.
     *
     * @return The updated double value held within the state machine memory.
     */
    public double getMemory() {
        return memory;
    }
}