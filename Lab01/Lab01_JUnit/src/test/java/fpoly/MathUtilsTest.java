package fpoly;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MathUtilsTest {
    private final MathUtils mathUtils = new MathUtils();

    @ParameterizedTest(name = "isPrime({0}) = true")
    @ValueSource(ints = {2, 3, 5, 13, 97})
    void isPrime_returnsTrueForPrimeNumbers(int n) {
        assertTrue(mathUtils.isPrime(n));
    }

    @ParameterizedTest(name = "isPrime({0}) = false")
    @ValueSource(ints = {-5, 0, 1, 4, 100})
    void isPrime_returnsFalseForNonPrimeNumbers(int n) {
        assertFalse(mathUtils.isPrime(n));
    }

    @ParameterizedTest(name = "max({0}, {1}, {2}) = {3}")
    @CsvSource({
        "1, 2, 3, 3",
        "9, 2, 3, 9",
        "1, 8, 3, 8",
        "-1, -2, -3, -1",
        "5, 5, 5, 5"
    })
    void max_returnsLargestOfThreeNumbers(int a, int b, int c, int expected) {
        assertEquals(expected, mathUtils.max(a, b, c));
    }
}
