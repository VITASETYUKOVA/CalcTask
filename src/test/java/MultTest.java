import com.epam.tat.module4.Calculator;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MultTest {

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
            "2, 3, 6",
            "-2, 3, -6",
            "0, 5, 0"
    })
    void testMultLong(long a, long b, long expected) {
        assertEquals(expected, calculator.mult(a, b));
    }

    @ParameterizedTest
    @CsvSource({
            "2.5, 3.0, 7.0",
            "2.0, 2.5, 5.0"
    })
    void testMultDouble(double a, double b, double expected) {
        assertEquals(expected, calculator.mult(a, b), 0.000001);
    }
}
