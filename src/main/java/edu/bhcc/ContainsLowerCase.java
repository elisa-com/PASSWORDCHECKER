package edu.bhcc;

/**
 * ContainsLowerCase Class
 * Checks that the password contains at least one lower case character.
 */
public class ContainsLowerCase implements PasswordRule {

    /**
     * Returns the rule Description.
     * @return rule description.
     */
    @Override
    public String getRuleDescription()
        {return "Password contains at least one lower case character.";}

    /**
     * Determines if the specified password is valid.
     * @param password
     * @return true or false.
     */
    @Override
    public boolean isValid(String password) {
        for (char c : password.toCharArray()) {
            if (Character.isLowerCase(c)) {
                return true;
            }
        }
        return false;
    }
}