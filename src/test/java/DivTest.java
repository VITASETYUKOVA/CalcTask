import com.epam.tat.module4.Calculator;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class DivTest {

    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    @AfterEach
    void tearDown() {
        calculator = null;
    }

    @ParameterizedTest
    @CsvSource({
            "6, 2, 3",
            "7, 2, 3",
            "-6, 2, -3"
    })
    void testDivLong(long a, long b, long expected) {
        assertEquals(expected, calculator.div(a, b));
    }

    @ParameterizedTest
    @CsvSource({
            "6.0, 2.0, 3.0",
            "7.5, 2.5, 3.0"
    })
    void testDivDouble(double a, double b, double expected) {
        assertEquals(expected, calculator.div(a, b), 0.000001);
    }

    @Test
    void testDivByZero() {
        assertThrows(NumberFormatException.class,
                () -> calculator.div(10L, 0L));
    }
}