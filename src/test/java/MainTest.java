import org.example.*;
import org.junit.jupiter.api.Test;
import util.Util;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    // Util class
    @Test
    void toTitleCase_singleWord() {
        String input = "hello";
        String expected = "Hello";
        String result = Util.toTitleCase(input);
        assertEquals(expected, result);
    }

    @Test
    void toTitleCase_multipleWords() {
        String input = "hello how are you";
        String expected = "Hello How Are You";
        String result = Util.toTitleCase(input);
        assertEquals(expected, result);
    }

    @Test
    void toTitleCase_null() {
        String input = null;
        String expected = null;
        String result = Util.toTitleCase(input);
        assertEquals(expected, result);
    }

    // Address class
    @Test
    void isPostalCodeValid_validUpper() {
        String input = "H3A1B2";
        boolean expected = true;
        boolean result = Address.isPostalCodeValid(input);
        assertEquals(expected, result);
    }

    @Test
    void isPostalCodeValid_validLower() {
        String input = "a1b2c3";
        boolean expected = true;
        boolean result = Address.isPostalCodeValid(input);
        assertEquals(expected, result);

        Address address = new Address(0, null, null, null, input);
        assertEquals("A1B2C3", address.getPostalCode());
    }

    @Test
    void isPostalCodeValid_wrongLength() {
        String input = "H3A1B";
        boolean expected = false;
        boolean result = Address.isPostalCodeValid(input);
        assertEquals(expected, result);
    }
}
