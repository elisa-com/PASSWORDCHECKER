package edu;

import edu.bhcc.MinimumLength;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * MinimumLength Unit Test.
 * Tests whether passwords meet the minimum length requirement.
 */
public class MinimumLengthTest {

    /**
     * Test a password that meets the minimum length requirement.
     */
    @Test
    public void PasswordWithMinimumLengthTest() {
        MinimumLength rule = new MinimumLength(8);
        assertTrue(rule.isValid("Cranberries"));
    }
    /**
     * Test a password that does not meet the minimum length requirement.
     */
    @Test
    public void PasswordWithoutMinimumLength() {
        MinimumLength rule = new MinimumLength(8);
        assertFalse(rule.isValid("Berries"));
    }

    /**
     * Test an empty password.
     */
    @Test
    public void EmptyPasswordTest() {
        MinimumLength rule = new MinimumLength(8);
        assertFalse(rule.isValid(""));
    }
}
