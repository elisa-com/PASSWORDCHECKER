package edu;

import edu.bhcc.ContainsUpperCase;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * ContainsUpperCase Unit Test.
 * Tests whether a password contains an upper case character.
 */
public class ContainsUpperCaseTest {

    /**
     * Test a password that contains an upper case character.
     */
    @Test
    public void PasswordWithUpperCaseTest() {
        ContainsUpperCase rule = new ContainsUpperCase();
        assertTrue(rule.isValid("Cranberries5"));
    }

    /**
     * Test a password that does not contain an upper case character.
     */
    @Test
    public void PasswordWithoutUpperCaseTest() {
        ContainsUpperCase rule = new ContainsUpperCase();
        assertFalse(rule.isValid("cranberries"));
    }

    /**
     * Test a password that is empty.
     */
    @Test
    public void EmptyPasswordTest() {
        ContainsUpperCase rule = new ContainsUpperCase();
        assertFalse(rule.isValid(""));
    }
}
