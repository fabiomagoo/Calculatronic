package br.com.fabiomagoo.calculatronic.structure.logger;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * <p><b>Concrete Low-Level Console Printer</b></p>
 *
 * <p><b>Architecture Rationale:</b> Fulfills logging by attaching metadata tags and timestamps, dumping
 * packets straight onto the standard terminal stream.</p>
 *
 * <p><b>SOLID Design:</b>
 * <ul>
 *   <li><b>Single Responsibility Principle (SRP):</b> Cares exclusively about time-formatting conversions
 *   and handling terminal out stream formatting layout rules.</li>
 * </ul>
 * </p>
 */
public class ConsoleLogger implements CalculatronicLogger {
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
    /**
     * Intercepts, prefixes, and prints log data to standard out stream.
     *
     * @param message The raw information to format and print.
     */
    @Override
    public void log(String message) {
        String timeStamp = LocalDateTime.now().format(FORMATTER);
        System.out.printf("[%s][Calc-Log]: %s%n", timeStamp, message);
    }
}