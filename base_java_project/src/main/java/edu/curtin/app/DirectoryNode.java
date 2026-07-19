package edu.curtin.app;

import java.util.ArrayList;
import java.util.List;

/**
 * Composite Pattern: DirectoryNode is a composite containing children.
 */
public class DirectoryNode implements ProjectNode 
{
    private final String name;
    private final List<ProjectNode> children;
    private final int indent;

    public DirectoryNode(String name, int indent) 
    {
        this.name = name;
        this.children = new ArrayList<>();
        this.indent = indent;
    }

    public void addChild(ProjectNode child) 
    {
        children.add(child);
    }

    @Override
    public String getName() 
    { 
        return name; 
    }

    @Override
    public int getIndent() 
    { 
        return indent; 
    }

    @Override
    public List<ProjectNode> getChildren() 
    { 
        return children; 
    }

    @Override
    public void report(CriteriaSet criteria, OutputStrategy output, int indent) throws AppFormException 
    {
        output.outputDirectory(this, criteria, indent);
    }
}