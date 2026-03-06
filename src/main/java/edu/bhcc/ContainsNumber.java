package edu.bhcc;

/**
 * ContainsNumber Class.
 * Checks that the password contains at least one number.
 */
public class ContainsNumber implements PasswordRule {
    /**
     * Return the Rule Description.
     * @return rule description.
     */
    @Override
    public String getRuleDescription() {
        return "Password contains at least one number";
    }

    /**
     * Determines if the specified password is valid.
     * @param password
     * @return true or false.
     */
    @Override
    public boolean isValid(String password) {
        for (char c : password.toCharArray()) {
            if (Character.isDigit(c))
                {return true;}}
        return false;
    }
}
