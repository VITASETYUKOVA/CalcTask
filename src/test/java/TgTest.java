import com.epam.tat.module4.Calculator;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TgTest {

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
            "0.0, NaN",
            "0.5, 1.0"
    })
    void testTg(double value, String expectedStr) {
        double expected = expectedStr.equals("NaN") ? Double.NaN : Double.parseDouble(expectedStr);
        assertEquals(expected, calculator.tg(value), 0.000001);
    }
}
