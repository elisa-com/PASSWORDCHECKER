package edu;

import edu.bhcc.ContainsSpecialChar;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * ContainsSpecialChar Unit Test.
 * Tests whether a password contains a special character.
 */
public class ContainsSpecialCharTest {

        /**
         * Tests a password that contains a special character.
         */
        @Test
        public void testValidSpecialCharacter() {
            ContainsSpecialChar rule = new ContainsSpecialChar("#$%");
            assertTrue(rule.isValid("Cranberries5%"));
        }

        /**
         * Tests a password that does not contain an upper case character.
         */
        @Test
        public void testInvalidSpecialCharacter() {
            ContainsSpecialChar rule = new ContainsSpecialChar("#$%");
            assertFalse(rule.isValid("Cranberries5"));
        }

        /**
         * Tests a password that is empty.
         */
        @Test
        public void testEmptyPassword() {
            ContainsSpecialChar rule = new ContainsSpecialChar("#$%");
            assertFalse(rule.isValid(""));
        }
}
