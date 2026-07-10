package br.com.fabiomagoo.calculatronic.domain.model;

import module java.base;
import br.com.fabiomagoo.calculatronic.domain.operations.Division;
import br.com.fabiomagoo.calculatronic.domain.operations.Operation;
import br.com.fabiomagoo.calculatronic.domain.operations.Subtract;
import br.com.fabiomagoo.calculatronic.domain.operations.Sum;
import br.com.fabiomagoo.calculatronic.structure.logger.CalculatronicLogger;

public class Calculatronic {
    private double memory;
    private final CalculatronicLogger logger;

    /**
     * Flexible Constructor Body - Validation befor initialization
     * @param memory - Initial memory to use
     * @param logger - Logger engine to use
     */
    public Calculatronic(double memory,  CalculatronicLogger logger) {
        Objects.requireNonNull(logger, "Logger cannot be null");
        this.memory = memory;
        this.logger = logger;
    }

    public void execute(Operation operation) {
        var valorAnterior = this.memory;

        //Pattern Matching + Switch Expression with exaustivity control
        this.memory = switch (operation){
            case Sum s -> this.memory + s.valor();
            case Subtract s -> this.memory - s.valor();
            case Division d -> {
                if(d.valor() == 0){
                    throw new ArithmeticException("Critical Error: impossible division by zero");
                }
                yield this.memory / d.valor();
            }
        };

        logger.log(String.format("Success: %.2f -> %.2f", valorAnterior, this.memory));

    }

    public double getMemory() {
        return memory;
    }
}