package edu.curtin.app;

import java.util.Scanner;

//Handles criteria input and management.

public class CriteriaManager 
{
    private final Scanner scanner;

    public CriteriaManager(Scanner scanner) 
    {
        this.scanner = scanner; // Scanner for user input
    }

    public CriteriaSet inputCriteria() throws AppFormException 
    {
        // Prompts user to input criteria line by line until a blank line is entered.
        // Returns a CriteriaSet containing the parsed criteria.
        System.out.println("Enter criteria (end with blank line):");
        CriteriaSet newSet = new CriteriaSet();
        while (true) {
            String line = scanner.nextLine();
            if (line.trim().isEmpty()) 
            {
                break;
            }
            try {
                newSet.addCriterion(Criterion.parse(line)); // Parse and add criterion
            } catch (IllegalArgumentException e) 
            {
                throw new AppFormException("Invalid criterion: " + line, e);
            }
        }
        if (newSet.isEmpty()) 
        {
            newSet.addCriterion(Criterion.defaultCriterion());
        }
        return newSet; // Returns the  CriteriaSet
    }
}
