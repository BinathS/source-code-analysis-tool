package edu.curtin.app;

/**
 * Strategy Pattern: LinePrintStrategy for "show" output.
 */
public class LinePrintStrategy implements OutputStrategy 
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
        System.out.printf("%s%s%s:%s\n", " ".repeat(indent), ANSI_CYAN, dir.getName(), ANSI_RESET);
        for (ProjectNode child : dir.getChildren()) 
        {
            child.report(criteria, this, indent + 2);
        }
    }

    @Override
    public void outputFile(FileNode file, CriteriaSet criteria, int indent) throws AppFormException 
    {
        System.out.printf("%s%s:\n", " ".repeat(indent), file.getName());
        for (String line : file.getLines()) 
        {
            if (criteria.matches(line)) {
                System.out.printf("%s%s%s%s\n", " ".repeat(indent + 2), ANSI_GREEN, line, ANSI_RESET);
                totalMatches++;
            }
        }
    }
}
