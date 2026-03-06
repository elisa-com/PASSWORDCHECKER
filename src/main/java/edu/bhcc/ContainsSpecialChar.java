package edu.bhcc;

/**
 * ContainsSpecialChar Class.
 * Checks that the password contains at least one of the specified special characters.
 */
public class ContainsSpecialChar implements PasswordRule{
    private final String specialCharacters;

    public ContainsSpecialChar(String specialCharacters) {
        this.specialCharacters = specialCharacters;
    }
    /**
     * Returns the Rule Description.
     * @return rule description.
     */
    @Override
    public String getRuleDescription() {
        return "Password contains at least one special character [#$%]\n";
    }

    /**
     * Determines if the specified password is valid.
     * @param password
     * @return true or false.
     */
    @Override
    public boolean isValid(String password) {
        for (char c : password.toCharArray()) {
            if (specialCharacters.indexOf(c) >= 0)
            { return true;}
        }
        return false;
    }
}
