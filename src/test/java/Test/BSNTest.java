package Test;

import org.example.BSNValidator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;


class BSNTest {

//Right
    @ParameterizedTest(name = "Goed als BSN  9 numbers heeft")
    @ValueSource(strings = { "816088445", "236684589", "330979255" })
    void validNineDigitBsn_returnsTrue(String input) {
        // Arrange
        // Act
        boolean actual = BSNValidator.isValid(input);
        // Assert
        assertTrue(actual);
    }

//cross-check
    @ParameterizedTest(name = "goed ok als heeft het spatie en streepje")
    @ValueSource(strings = { "816 088 445", "816-088-445" })
    void validWithSeparators_spacesAndDashes_areAllowed(String input) {
        // Arrange
        // Act
        boolean actual = BSNValidator.isValid(input);
        // Assert
        assertTrue(actual);
    }

    //boundery
    @ParameterizedTest(name = "als het 8 nummers heeft dan 0 ervoor")
    @ValueSource(strings = { "10000008", "10000021" })
    void eightDigitInput_becomesValidWhenZeroPutInFront(String input) {
        // Arrange
        // Act
        boolean actual = BSNValidator.isValid(input);
        // Assert
        assertTrue(actual);
    }

    //False BSN

    //confermance
    @ParameterizedTest(name = "als het geen nummer is ongeldig")
    @ValueSource(strings = { "12A45B789", "abc", "1234abc789" })
    void nonDigits_returnFalse(String input) {
        // Arrange
        // Act
        boolean actual = BSNValidator.isValid(input);
        // Assert
        assertFalse(actual);
    }

    //range length
    @ParameterizedTest(name = "als het te lang of tekort is ongeldig")
    @ValueSource(strings = { "1234567", "1234567890" })
    void wrongLength_returnFalse(String input) {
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

    //right
    @ParameterizedTest(name = "als het verkeerde checksumis dan  ongeldig")
    @ValueSource(strings = { "123456789", "111111111" })
    void wrongChecksum_returnFalse(String input) {
        // Arrange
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
