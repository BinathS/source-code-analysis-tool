package edu.curtin.app;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;


public class ProjectNodeFactory 
{
    private static final Logger logger = Logger.getLogger(ProjectNodeFactory.class.getName());
    // Recursively builds the project tree from the filesystem.from the given root directory.
    
    public static ProjectNode buildTree(File root) throws AppFormException
    {
    logger.info(() -> "Starting to build project tree from root: " + root.getPath());
        ProjectNode node = buildTree(root, 0); // Start with indent level 0
    logger.info(() -> "Finished building project tree for root: " + root.getPath());
        return node;
    }

    private static ProjectNode buildTree(File file, int indent) throws AppFormException
    {
        // Base case: if file is a directory, create DirectoryNode and recurse for children
        if (file.isDirectory()) 
        {
            // Create a DirectoryNode for the directory
                logger.info(() -> "Processing directory: " + file.getPath());
                DirectoryNode dirNode = new DirectoryNode(file.getName(), indent);
                File[] files = file.listFiles(); // List child files/directories
                if (files != null) 
                {
                    for (File f : files) 
                    {
                        try {
                            dirNode.addChild(buildTree(f, indent + 2)); // Increase indent for children
                        } catch (AppFormException e) {
                            logger.warning(() -> "Skipping child due to error: " + f.getPath() + " - " + e.getMessage());
                        }
                    }
                }
                logger.info(() -> "Created DirectoryNode: " + file.getName());
                return dirNode;

        } 
        else if (file.isFile())  // Base case: if file is a regular file, create FileNode
        {
            // Read the file contents
            List<String> lines = new ArrayList<>();
                logger.info(() -> "Processing file: " + file.getPath());
                try (BufferedReader reader = new BufferedReader(new FileReader(file))) 
                {
                    String line;
                    while ((line = reader.readLine()) != null) 
                    {
                        lines.add(line);
                    }
                    logger.info(() -> "Read " + lines.size() + " lines from file: " + file.getPath());
                } 
                catch (IOException e) 
                {
                    logger.severe(() -> "Failed to read file: " + file.getPath() + " - " + e.getMessage());
                    throw new AppFormException("Failed to read file: " + file.getPath(), e);
                }
                logger.info(() -> "Created FileNode: " + file.getName());
                return new FileNode(file.getName(), lines, indent);
        }
        else 
        {
                logger.warning(() -> "Unknown file type encountered: " + file.getPath());
                throw new AppFormException("Unknown file type: " + file.getPath());
        }
    }
}