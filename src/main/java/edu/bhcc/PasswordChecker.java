package edu.bhcc;

import java.util.ArrayList;

/**
 * PasswordChecker Class
 * Checks password validity using the provided rules.
 */
public class PasswordChecker {

    private final ArrayList<PasswordRule> rules;

    /**
     * PasswordChecker Constructor.
     * @param rules list of PasswordRule to be used for validation
     */
    public PasswordChecker(ArrayList<PasswordRule> rules) { this.rules = rules; }

    /**
     * Validate Method
     * Validates the password through all rules.
     * @param password the password to check
     * @return PasswordResults object containing lists of passed and failed rules
     */
    public PasswordResults validate(String password)
    {
        ArrayList<String> passed = new ArrayList<>(); // list to store descriptions of rules that passed
        ArrayList<String> failed = new ArrayList<>(); // list to store descriptions of rules that failed

        for (PasswordRule rule : rules)
        {
            if (rule.isValid(password)) { passed.add(rule.getRuleDescription()); }

            else { failed.add(rule.getRuleDescription()); }
        }

        return new PasswordResults(passed, failed);
    }
}