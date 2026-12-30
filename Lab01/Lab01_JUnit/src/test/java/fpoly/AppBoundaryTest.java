package fpoly;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class AppBoundaryTest {
    private final App app = new App();

    @ParameterizedTest(name = "isEvenNumber({0}) = {1}")
    @CsvSource({
        "3, false",
        "0, true",
        "-6, true"
    })
    void isEvenNumber_handlesOddZeroAndNegativeInputs(int number, boolean expected) {
        assertEquals(expected, app.isEvenNumber(number));
    }
}
