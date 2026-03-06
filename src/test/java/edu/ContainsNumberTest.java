package edu;

import edu.bhcc.ContainsNumber;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * ContainsNumberT Unit Test.
 * Tests whether a password contains a number.
 */
public class ContainsNumberTest {

    /**
     * Tests a password that contains a number.
     */
    @Test
    public void PasswordWithNumberTest() {
        ContainsNumber rule = new ContainsNumber();
        assertTrue(rule.isValid("Cranberries5"));
    }

    /**
     * Tests a password that does not contain a number.
     */
    @Test
    public void PasswordWithoutNumberTest() {
        ContainsNumber rule = new ContainsNumber();
        assertFalse(rule.isValid("Cranberries"));
    }

    /**
     * Tests a password that is empty.
     */
    @Test
    public void EmptyPasswordTest() {
        ContainsNumber rule = new ContainsNumber();
        assertFalse(rule.isValid(""));
    }
}
