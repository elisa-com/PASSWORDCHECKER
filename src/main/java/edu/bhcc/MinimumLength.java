package edu.bhcc;

/**
 * MinimumLength Class.
 * Checks that the password is >= N characters.
 * N must be configurable.
 */
public class MinimumLength implements PasswordRule{
    private int minimumLength;

    /**
     * Constructor.
     * @param minimumLength minimum required length for the password to be valid
     */
    public MinimumLength(int minimumLength) { this.minimumLength = minimumLength;}

    /**
     * getRuleDescription Method
     * Returns a String describing the password rule
     * @return rule description.
     */
    @Override
    public String getRuleDescription() { return "Password length >= " + minimumLength; }

    /**
     * isValid Method
     * Determines if the specified password is valid.
     * @param password
     * @return true or false.
     */
    @Override
    public boolean isValid(String password) { return password.length() >= minimumLength; }
}
