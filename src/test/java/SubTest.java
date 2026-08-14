import com.epam.tat.module4.Calculator;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SubTest {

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
            "5, 3, 2",
            "-2, 3, -5",
            "0, 0, 0"
    })
    void testSubLong(long a, long b, long expected) {
        assertEquals(expected, calculator.sub(a, b));
    }

    @ParameterizedTest
    @CsvSource({
            "5.5, 2.5, 3.0",
            "-2.5, 1.5, -4.0"
    })
    void testSubDouble(double a, double b, double expected) {
        assertEquals(expected, calculator.sub(a, b), 0.000001);
    }
}