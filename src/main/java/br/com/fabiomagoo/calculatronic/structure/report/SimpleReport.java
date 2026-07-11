package br.com.fabiomagoo.calculatronic.structure.report;

import br.com.fabiomagoo.calculatronic.domain.model.Calculatronic;

/**
 * <p><b>Concrete Simple ASCII Terminal Presenter</b></p>
 *
 * <p><b>Architecture Rationale:</b> Handles end-user aesthetic framing formatting, generating clean boundary lines for readability.</p>
 *
 * <p><b>SOLID Design:</b>
 * <ul>
 *   <li><b>Single Responsibility Principle (SRP):</b> Has exactly one reason to mutate: structural adjustments to the output layout design.</li>
 * </ul>
 * </p>
 */
public class SimpleReport implements CalculatronicReport {
    /**
     * Extracts memory state and renders a framed view in the console terminal.
     *
     * @param calc The calculator instance containing target state.
     */
    public void generateReport(Calculatronic calc) {
        System.out.println("\n========================================");
        System.out.println("        ESTADO FINAL DA MEMORIA         ");
        System.out.println("========================================");
        System.out.printf(" Saldo Atual: %.4f%n", calc.getMemory());
        System.out.println("========================================\n");
    }

}
