package edu.curtin.app;

/**
 * Strategy Pattern: OutputStrategy for output formatting.
 */
public interface OutputStrategy 
{
    void output(ProjectNode node, CriteriaSet criteria) throws AppFormException;
    void outputDirectory(DirectoryNode dir, CriteriaSet criteria, int indent) throws AppFormException;
    void outputFile(FileNode file, CriteriaSet criteria, int indent) throws AppFormException;
}