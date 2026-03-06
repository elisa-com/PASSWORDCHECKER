package edu.bhcc;

import java.util.ArrayList;

/**
 * PasswordResults Class
 * Stores results of the password rules that passed and failed.
 */
public class PasswordResults {

    private final ArrayList<String> rulesPassed;
    private final ArrayList<String> rulesFailed;

    /**
     * PasswordResults Constructor
     * @param rulesPassed list of rule descriptions that passed
     * @param rulesFailed list of rule descriptions that failed
     */
    public PasswordResults(ArrayList<String> rulesPassed, ArrayList<String> rulesFailed)
    {
        this.rulesPassed = rulesPassed;
        this.rulesFailed = rulesFailed;
    }

    /**
     * Returns list of rules that passed.
     * @return rulesPassed list
     */
    public ArrayList<String> getRulesPassed() { return rulesPassed; }

    /**
     * Returns list of rules that failed.
     * @return rulesFailed list
     */
    public ArrayList<String> getRulesFailed() { return rulesFailed; }
}