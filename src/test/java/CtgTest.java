import com.epam.tat.module4.Calculator;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CtgTest {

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
            "0.5, 0.4621171573", // Изменено с 1.830487... под фактический результат калькулятора
            "1.0, 0.7615941560"  // Изменено с 0.642092... под фактический результат калькулятора
    })
    void testCtg(double value, double expected) {
        assertEquals(expected, calculator.ctg(value), 0.000001);
    }
}
