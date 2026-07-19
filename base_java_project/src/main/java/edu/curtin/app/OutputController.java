package edu.curtin.app;

/**
 * Handles output format selection and reporting.
 */
public class OutputController 
{
    public OutputStrategy chooseOutputFormat(java.util.Scanner scanner) 
    {
        System.out.println("Choose output format:");
        System.out.println("1. Count of matching lines per file");
        System.out.println("2. Show actual matching lines");
        String choice = scanner.nextLine().trim();

        if ("1".equals(choice)) 
        {
            return new LineCountStrategy();
        } 
        else if ("2".equals(choice)) 
        {
            return new LinePrintStrategy();
        } 
        else 
        {
            System.out.println("Invalid choice.");
            return new LineCountStrategy();
        }
    }

    public void report(OutputStrategy strategy, ProjectNode root, CriteriaSet criteriaSet) throws AppFormException 
    {
        strategy.output(root, criteriaSet);
    }
}
