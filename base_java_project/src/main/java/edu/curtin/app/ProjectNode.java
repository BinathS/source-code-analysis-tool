package edu.curtin.app;

import java.util.List;

// Component in Composite Pattern representing both files and directories.

public interface ProjectNode 
{
    String getName();
    int getIndent();
    List<ProjectNode> getChildren(); // For directories, returns children; for files, returns empty list.
    void report(CriteriaSet criteria, OutputStrategy output, int indent) throws AppFormException;
}