package edu.curtin.app;

/**
 * Strategy Pattern: LineCountStrategy for "count" output.
 */
public class LineCountStrategy implements OutputStrategy
{
    // ANSI color codes for console output to view the matched lines in green and directories in cyan
    public static final String ANSI_RESET = "\u001B[0m"; // Reset color
    public static final String ANSI_GREEN = "\u001B[32m"; // Green color for matched lines
    public static final String ANSI_CYAN = "\u001B[36m"; // Cyan color for directories
    private int totalMatches = 0;

    @Override
    public void output(ProjectNode node, CriteriaSet criteria) throws AppFormException 
    {
        totalMatches = 0;

        System.out.println("=== Report Start ===");
        node.report(criteria, this, node.getIndent());
        System.out.printf("%sTotal matching lines: %s%d%s\n", " ".repeat(0), ANSI_GREEN, totalMatches, ANSI_RESET);
        System.out.println("=== Report End ===\n");
    }

    @Override
    public void outputDirectory(DirectoryNode dir, CriteriaSet criteria, int indent) throws AppFormException 
    {
        int total = 0;

        System.out.printf("%s%s%s:%s\n", " ".repeat(indent), ANSI_CYAN, dir.getName(), ANSI_RESET);

        for (ProjectNode child : dir.getChildren()) 
        {
            if (child instanceof DirectoryNode) 
            {
                outputDirectory((DirectoryNode) child, criteria, indent + 2);
            } 
            else if (child instanceof FileNode) 
            {
                int count = countMatches((FileNode) child, criteria);
                if (count > 0)
                {
                    System.out.printf("%s%s: %s%d lines%s\n", " ".repeat(indent + 2), child.getName(), ANSI_GREEN, count, ANSI_RESET);
                } 
                else 
                {
                    System.out.printf("%s%s: %d lines\n", " ".repeat(indent + 2), child.getName(), count);
                }
                total += count;
                totalMatches += count;
            }
        }

        if (total > 0) 
        {
            System.out.printf("%s%s: %s%d lines%s\n", " ".repeat(indent), dir.getName(), ANSI_GREEN, total, ANSI_RESET);
        } 
        else 
        {
            System.out.printf("%s%s: %d lines\n", " ".repeat(indent), dir.getName(), total);
        }
    }

    @Override
    public void outputFile(FileNode file, CriteriaSet criteria, int indent) throws AppFormException 
    {
        int count = countMatches(file, criteria);

        if (count > 0) 
        {
            System.out.printf("%s%s: %s%d lines%s\n", " ".repeat(indent), file.getName(), ANSI_GREEN, count, ANSI_RESET);
        } 
        else {
            System.out.printf("%s%s: %d lines\n", " ".repeat(indent), file.getName(), count);
        }

        totalMatches += count;
    }

    private int countMatches(FileNode file, CriteriaSet criteria) 
    {
        int count = 0;
        for (String line : file.getLines()) 
        {
            if (criteria.matches(line)) 
            {
                count++;
            }
        }
        
        return count;
    }
}
