package edu.curtin.app;

import java.util.Collections;
import java.util.List;

/**
 * Composite Pattern: FileNode is a leaf containing file content.
 */
public class FileNode implements ProjectNode 
{
    private final String name;
    private final List<String> lines;
    private final int indent;

    public FileNode(String name, List<String> lines, int indent) 
    {
        this.name = name;
        this.lines = lines;
        this.indent = indent;
    }

    public List<String> getLines() 
    { 
        return lines; 
    }

    @Override
    public String getName() 
    { 
        return name; 
    }

    @Override
    public int getIndent() { return indent; }

    @Override
    public List<ProjectNode> getChildren() { return Collections.emptyList(); }

    @Override
    public void report(CriteriaSet criteria, OutputStrategy output, int indent) throws AppFormException {
        output.outputFile(this, criteria, indent);
    }
}