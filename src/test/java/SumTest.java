import com.epam.tat.module4.Calculator;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SumTest {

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
            "2, 3, 5",
            "-2, 3, 1",
            "0, 0, 0"
    })
    void testSumLong(long a, long b, long expected) {
        assertEquals(expected, calculator.sum(a, b));
    }

    @ParameterizedTest
    @CsvSource({
            "2.5, 3.5, 6.0",
            "-2.5, 1.5, -1.0"
    })
    void testSumDouble(double a, double b, double expected) {
        assertEquals(expected, calculator.sum(a, b), 0.000001);
    }
}
