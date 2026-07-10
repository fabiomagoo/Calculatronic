package br.com.fabiomagoo.calculatronic.structure.report;

import br.com.fabiomagoo.calculatronic.domain.model.Calculatronic;

public class SimpleReport implements CalculatronicReport {
    public void generateReport(Calculatronic calc) {
        System.out.println("\n========================================");
        System.out.println("        ESTADO FINAL DA MEMÓRIA         ");
        System.out.println("========================================");
        System.out.printf(" Saldo Atual: %.4f%n", calc.getMemory());
        System.out.println("========================================\n");
    }
}
