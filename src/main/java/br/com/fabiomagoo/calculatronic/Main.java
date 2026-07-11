package br.com.fabiomagoo.calculatronic;

// Java 25 Feature: Module Import Declaration (JEP 511)
// Clean single-statement module importing for all core java utilities and IO classes.
import module java.base;
import br.com.fabiomagoo.calculatronic.domain.model.Calculatronic;
import br.com.fabiomagoo.calculatronic.domain.operations.Addition;
import br.com.fabiomagoo.calculatronic.domain.operations.Division;
import br.com.fabiomagoo.calculatronic.domain.operations.Subtraction;
import br.com.fabiomagoo.calculatronic.structure.logger.ConsoleLogger;
import br.com.fabiomagoo.calculatronic.structure.report.SimpleReport;

/**
 * <p><b>Application Context Bootstrapper</b></p>
 *
 * <p><b>Architecture Rationale:</b> Serves as the Dependency Injection framework root. It assembles the
 * concrete logging plugins, spawns the core domain engine, and schedules processing loops.</p>
 */
public class Main {

    /**
     * Bootstraps the application dependencies.
     *
     * <p><b>Java 25 Feature (Instance Main Methods - JEP 512):</b> Employs a clean, non-static execution
     * entry point, removing classic {@code public static void main(String[] args)} requirements to launch
     * operations straight inside a type-safe instantiation runtime context.</p>
     */
    void main() {
        var logger = new ConsoleLogger();
        var calculator = new Calculatronic(100.0, logger);
        var report = new SimpleReport();

        System.out.println("Starting mathematical pipeline...");

        calculator.execute(new Addition(50.5));
        calculator.execute(new Subtraction(25.0));

        try {
            calculator.execute(new Division(0));
        } catch (ArithmeticException e) {
            System.err.println("[CAPTURED ERROR]: " + e.getMessage());
        }

        calculator.execute(new Division(4));

        report.generateReport(calculator);
    }
}