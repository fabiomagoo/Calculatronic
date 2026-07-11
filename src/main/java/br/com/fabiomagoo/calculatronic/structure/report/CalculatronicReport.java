package br.com.fabiomagoo.calculatronic.structure.report;

import br.com.fabiomagoo.calculatronic.domain.model.Calculatronic;
import br.com.fabiomagoo.calculatronic.structure.logger.CalculatronicLogger;

/**
 * <p><b>Reporting & Visualization Abstraction Layer</b></p>
 *
 * <p><b>Architecture Rationale:</b> A math engine should just compute. Formatting numbers into stylized layouts
 * or exporting states is a presentation-tier task that does not belong in the domain layer.</p>
 *
 * <p><b>SOLID Design:</b>
 * <ul>
 *   <li><b>Interface Segregation Principle (ISP):</b> Segregating layout/printing requirements away from core mathematical contracts prevents domain clients from dragging in presentation bloat they never invoke.</li>
 * </ul>
 * </p>
 */
public interface CalculatronicReport {
    /**
     * Processes an instance state to generate a presentation wrapper layout.
     *
     * @param calc The calculator engine target instance to evaluate.
     */
    void generateReport(Calculatronic calc);
}