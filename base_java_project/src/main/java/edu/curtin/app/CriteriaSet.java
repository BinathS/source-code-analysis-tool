
package edu.curtin.app;

import java.util.HashSet;
import java.util.Set; // For storing unique criteria



public class CriteriaSet 
{
    private final Set<Criterion> criteria = new HashSet<>();

    public void addCriterion(Criterion c) 
    {
        criteria.add(c); // HashSet ensures uniqueness.
    }

    public boolean isEmpty() 
    { 
        return criteria.isEmpty(); // Check if no criteria have been added.
    }


    /**
     * Checks if a line matches the current set of criteria.
     * How it works:
     * - Iterates through all Criterion objects in the set.
     * - If any EXCLUDE criterion matches the line, the line is immediately rejected (returns false).
     * - If any INCLUDE criterion matches the line, it is marked as included.
     * - After checking all criteria, the line is accepted only if at least one INCLUDE criterion matched and no EXCLUDE matched.
     */
    
    public boolean matches(String line) 
    {
        boolean included = false; // Track if any INCLUDE criterion matches.
        for (Criterion c : criteria) // Iterate through all criteria
        {
            // Check if the criterion matches the line
            if (c.getMode() == Criterion.Mode.EXCLUDE && c.matches(line)) 
            {
                return false;
            }
            if (c.getMode() == Criterion.Mode.INCLUDE && c.matches(line)) {
                included = true;
            }
        }
        return included;
    }
}