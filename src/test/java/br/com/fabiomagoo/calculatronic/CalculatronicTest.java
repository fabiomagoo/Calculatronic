package br.com.fabiomagoo.calculatronic;

import br.com.fabiomagoo.calculatronic.domain.model.Calculatronic;
import br.com.fabiomagoo.calculatronic.domain.operations.*;
import br.com.fabiomagoo.calculatronic.structure.logger.CalculatronicLogger;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

@DisplayName("Calculatronic Engine - Fluent testing ")
class CalculatronicTest {

    private MockLogger mockLogger;
    private Calculatronic calculatronic;
    private static final double BASELINE_MEMORY = 100.50;

    @BeforeEach
    public void setup() {
        mockLogger = new MockLogger();
        this.calculatronic = new Calculatronic(BASELINE_MEMORY, mockLogger);
    }

    @Nested
    @DisplayName("Basic Arithmetic Tests")
    class BasicArithmeticTests {

        @Test
        @DisplayName("Should add correcly")
        public void additionCorretly() {
            calculatronic.execute(new Addition(100));
            assertThat( calculatronic.getMemory())
                    .as("Validating if calculatronic memory is as expected")
                    .isEqualTo(200.5)
                    .isPositive()
                    .isGreaterThan(BASELINE_MEMORY);

            assertThat( mockLogger.isLogCalled()).isTrue();
        }

        @Test
        @DisplayName("Should subtract correcly")
        public void subtractionCorretly() {
            calculatronic.execute(new Subtraction(20));
            assertThat( calculatronic.getMemory())
                    .as("Validating if calculatronic memory is as expected")
                    .isEqualTo(80.5)
                    .isPositive()
                    .isLessThan(BASELINE_MEMORY);

            assertThat( mockLogger.isLogCalled()).isTrue();
        }

        @Test
        @DisplayName("Should divide correcly")
        public void divisionCorretly() {
            calculatronic.execute(new Division(4));
            assertThat( calculatronic.getMemory())
                    .as("Validating if calculatronic memory is as expected")
                    .isEqualTo(25.125)
                    .isCloseTo(25.125, within(0.001));
        }
    }

    @Nested
    @DisplayName("Fluent Architectural Invariant Tests")
    class ArchitecturalInvariants {

        @Test
        @DisplayName("LSP Guard: Division by zero must fail fast and keep memory intact")
        void shouldThrowExceptionOnDivisionByZero() {
            // No AssertJ, capturar e validar exceções é uma experiência fluida e elegante
            assertThatThrownBy(() -> calculatronic.execute(new Division(0)))
                    .isInstanceOf(ArithmeticException.class)
                    .hasMessageContaining("Critical Error: impossible division by zero");

            // Garantindo o Liskov Substitution Principle (LSP)
            assertThat(calculatronic.getMemory())
                    .as("Memory must remain untouched after a failed structural operation")
                    .isEqualTo(BASELINE_MEMORY);
        }

        @Test
        @DisplayName("DIP Guard: Constructor must deny null injections immediately")
        void shouldFailFastWhenInstantiatedWithNullLogger() {
            assertThatThrownBy(() -> new Calculatronic(10.0, null))
                    .isInstanceOf(NullPointerException.class)
                    .hasMessage("Logger cannot be null");
        }
    }

    /**
     * Made internal class to make use of Test Stubbing tecnich
     * It has only the purpose to collect test metrics
     * separeting it in a outside class whould polute the project
     */
    static class MockLogger implements CalculatronicLogger {
        private boolean logCalled = false;

        @Override
        public void log(String message) {
            this.logCalled = true;
        }

        public boolean isLogCalled() {
            return this.logCalled;
        }
    }



}
