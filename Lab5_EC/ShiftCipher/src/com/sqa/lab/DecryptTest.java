package com.sqa.lab;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class DecryptTest {
    private final ShiftCipher cipher = new ShiftCipher();

    @DisplayName("Encrypt TC001-TC005 valid EC")
    @ParameterizedTest(name = "TC{0}:encrypt(\"{1}\",{2} = {3})")
    @CsvSource({
        "001, CAITLYN,  0,   CAITLYN",
        "002, HFNYQDS,  5,   CAITLYN",
        "003, FDMVHHVI, -5,  KIRAMMAN",
        "004, GEMXPCR,  30,  CAITLYN",
        "005, YWEPHUJ,  -30, CAITLYN"
    })
        void testEncryptValid(String tcId, String plainText, int key, String expected) {
        assertEquals(expected, cipher.decrypt(plainText, key));
    }

    @DisplayName("TC006 encrypt ciphertext is null")
    @Test
    void testEncryptNullText() {
        IllegalArgumentException ex = assertThrows(
            IllegalArgumentException.class, () -> cipher.encrypt(null, 5));
        assertEquals(("Empty string is not accepted!!"), ex.getMessage());
    }

    @DisplayName("TC007 encrypt ciphertext space")
    @Test
    void testEncryptSpaceText() {
        IllegalArgumentException ex = assertThrows(
            IllegalArgumentException.class, () -> cipher.encrypt("HFNYQDS PNWFRRFS", 5));
        assertEquals(("The input message must be A-Z without a space: ' '"), ex.getMessage());
    }

    @DisplayName("TC008 encrypt ciphertext is empty")
    @Test
    void testEncryptEmptyText() {
        IllegalArgumentException ex = assertThrows(
            IllegalArgumentException.class, () -> cipher.encrypt("", 5));
        assertEquals(("Empty string is not accepted!!"), ex.getMessage());
    }

    @DisplayName("TC009 encrypt ciphertext is number")
    @Test
    void testEncryptNumberText() {
        IllegalArgumentException ex = assertThrows(
            IllegalArgumentException.class, () -> cipher.encrypt("HFNYQDS67", 5));
        assertEquals(("The input message must be A-Z without a space: '6'"), ex.getMessage());
    }

    @DisplayName("TC009 encrypt ciphertext is symbol")
    @Test
    void testEncryptSymbolText() {
        IllegalArgumentException ex = assertThrows(
            IllegalArgumentException.class, () -> cipher.encrypt("PNWFRRFS@&@", 5));
        assertEquals(("The input message must be A-Z without a space: '@'"), ex.getMessage());
    }

}
