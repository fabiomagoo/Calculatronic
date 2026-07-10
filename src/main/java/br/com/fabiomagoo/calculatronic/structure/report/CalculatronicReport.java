package br.com.fabiomagoo.calculatronic.structure.report;

import br.com.fabiomagoo.calculatronic.domain.model.Calculatronic;
import br.com.fabiomagoo.calculatronic.structure.logger.CalculatronicLogger;

public interface CalculatronicReport extends CalculatronicLogger {
    void generateReport(Calculatronic calc);
}