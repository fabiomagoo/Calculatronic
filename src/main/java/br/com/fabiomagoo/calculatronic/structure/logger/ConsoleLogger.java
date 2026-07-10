package br.com.fabiomagoo.calculatronic.structure.logger;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ConsoleLogger implements CalculatronicLogger {
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
    @Override
    public void log(String message) {
        String timeStamp = LocalDateTime.now().format(FORMATTER);
        System.out.printf("[%s][Calc-Log]: %s%n", timeStamp, message);
    }
}