package Test;

import org.example.BSNValidator;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;


public class BSNTest {

    @Test
    void validNineDigitBsn_returnsTrue() {
        // Rigth BSN
        assertTrue(BSNValidator.isValid("816088445"));
        assertTrue(BSNValidator.isValid("236684589"));
        assertTrue(BSNValidator.isValid("330979255"));
    }

    @Test

    void validWithSeparators_spacesAnddashes_areAllowed() {
        assertTrue(BSNValidator.isValid("816 088 445"));
        assertTrue(BSNValidator.isValid("816-088-445"));
    }

    @Test
    void eightDigitInput_becomesValidWhenZeroPutInfront() {
        // bij 8 cijfers een 0 ervoor plaatsen
        assertTrue(BSNValidator.isValid("10000008"));
        assertTrue(BSNValidator.isValid("10000021"));

    }

    //False BSN

    @Test
    void nonDigits_returnFalse() {
        assertFalse(BSNValidator.isValid("12A45B789"));
        assertFalse(BSNValidator.isValid("abc"));
    }

    @Test
    void wrongLength_returnFalse() {
        assertFalse(BSNValidator.isValid("1234567"));
        assertFalse(BSNValidator.isValid("1234567890"));
    }

    @Test
    void allZeros_returnFalse() {
        assertFalse(BSNValidator.isValid("000000000"));
    }

    @Test
    void wrongChecksum_returnFalse() {
        assertFalse(BSNValidator.isValid("123456789"));
        assertFalse(BSNValidator.isValid("111111111"));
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

}
