package Test;

import org.example.BSNValidator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

/**
 * - AAA (Arrange, Act, Assert) met commentblokken.
 * - FIRST: snel (timeout), onafhankelijk (1 assert per testcase), repeatable, self-validating, timely.
 * - Right-BICEP (subset die zinvol is): Right, Boundaries, Cross-checking, Errors, Performance.
 * - CORRECT (subset): Conformance, Range/Length, Existence.
 */
class BSNTest {

//Right boundery cross-check
    @ParameterizedTest(name = "moet true geven als het voldoet aan(9-cijferig, 8-cijferig+0 ervoor met separators)")
    @ValueSource(strings = { "816088445", "236684589", "330979255", "10000008", "10000021", "816 088 445", "816-088-445" })
    void forValidInputs_returnsTrue(String input) {
        // Arrange
        // Act
        boolean actual = BSNValidator.isValid(input);
        // Assert
        assertTrue(actual);
    }


    //False BSN

    //confermance length right
    @ParameterizedTest(name = "als het geen nummer, het te lang of te kort is of verkeerde checksum is ongeldig")
    @ValueSource(strings = { "12A45B789", "abc", "1234abc789",  "1234567", "1234567890", "123456789", "111111111"  })
    void nonDigitsOrWrongLength_returnFalse(String input) {
        // Arrange
        // Act
        boolean actual = BSNValidator.isValid(input);
        // Assert
        assertFalse(actual);
    }

    @Test
    void allZeros_returnFalse() {
        // Arrange
        String input = "000000000";
        // Act
        boolean actual = BSNValidator.isValid(input);
        // Assert
        assertFalse(actual);
    }


    @Test
    void emptyOrNondigits_returnsFalse() {
        assertFalse(BSNValidator.isValid(""));
        assertFalse(BSNValidator.isValid(" "));
        assertFalse(BSNValidator.isValid("   "));
        assertFalse(BSNValidator.isValid("abc"));
        assertFalse(BSNValidator.isValid("1234abc789"));
    }

    @Test
    void nullInput_returnsFalse() {
        assertFalse(BSNValidator.isValid(null));
    }

    // performance alle checks onder 1s
    @Test
    @DisplayName("Performance: alle validaties onder 1 seconde")
    void performance_underOneSecond() {
        // Arrange
        String[] samples = {
                "816088445", "236684589", "330979255",
                "816-088-445", "816 088 445",
                "1234567", "1234567890", "000000000",
                "12A45B789", "abc", "", "   "
        };
        // Act + Assert
        assertTimeout(Duration.ofSeconds(1), () -> {
            for (String s : samples) {
                BSNValidator.isValid(s);
            }
        });
    }

}
