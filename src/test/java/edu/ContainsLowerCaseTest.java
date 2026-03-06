package edu;

import edu.bhcc.ContainsLowerCase;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * ContainsLowerCase Unit Test.
 * Tests whether a password contains a lower case character.
 */
public class ContainsLowerCaseTest {

    /**
     * Tests a password that contains a lower case character.
     */
    @Test
    public void PasswordWithLowerCaseTest() {
        ContainsLowerCase rule = new ContainsLowerCase();
        assertTrue(rule.isValid("Cranberries5"));
    }

    /**
     * Tests a password that does not contain a lower case character.
     */
    @Test
    public void PasswordWithoutLowerCaseTest() {
        ContainsLowerCase rule = new ContainsLowerCase();
        assertFalse(rule.isValid("CRANBERRIES"));
    }

    /**
     * Tests a password that is empty.
     */
    @Test
    public void EmptyPasswordTest() {
        ContainsLowerCase rule = new ContainsLowerCase();
        assertFalse(rule.isValid(""));
    }
}
