package edu.bhcc;

/**
 * ContainsUpperCase Class.
 * Checks that the password contains at least one upper case character.
 */
public class ContainsUpperCase implements PasswordRule{
    /**
     * Returns the rule Description.
     * @return rule description.
     */
    @Override
    public String getRuleDescription() { return "Password contains at least one upper case character."; }

    /**
     * Determines if the specified password is valid.
     * @param password
     * @return true or false.
     */
    @Override
    public boolean isValid(String password) {
        for (char c : password.toCharArray())
            {if (Character.isUpperCase(c))
             { return true;}}

        return false;
    }
}
