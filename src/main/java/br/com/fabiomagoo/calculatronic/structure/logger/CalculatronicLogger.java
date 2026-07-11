package br.com.fabiomagoo.calculatronic.structure.logger;

/**
 * <p><b>Telemetry Logging Abstraction Layer</b></p>
 *
 * <p><b>Architecture Rationale:</b> Production architectures rarely print purely to standard system streams.
 * They route to log-rotation files, metric caches, or clouds. This acts as an isolated pipeline contract.</p>
 *
 * <p><b>SOLID Design:</b>
 * <ul>
 *   <li><b>Dependency Inversion Principle (DIP):</b> Acts as the boundary abstraction allowing the high-level
 *   domain to drive events without coupling itself to underlying target sinks.</li>
 * </ul>
 * </p>
 */
public interface CalculatronicLogger {
    /**
     * Dispatches an event log message to the configured infrastructure resource.
     *
     * @param message The raw informational event details string.
     */
    void log(String message);
}