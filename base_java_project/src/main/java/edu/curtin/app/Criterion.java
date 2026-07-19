package edu.curtin.app;

import java.util.regex.Pattern;

/**
 * Strategy Pattern: Criterion is a strategy for matching lines.
 */
public class Criterion 
{
    public enum Type { TEXT, REGEX } // Type of matching
    public enum Mode { INCLUDE, EXCLUDE } // Inclusion or exclusion

    private final Mode mode; // INCLUDE or EXCLUDE
    private final Type type; // TEXT or REGEX
    private final String pattern; // The text or regex pattern
    private final Pattern regexPattern; // Compiled regex pattern if type is REGEX

    public Criterion(Mode mode, Type type, String pattern) 
    {
        // Initialize fields
        this.mode = mode;
        this.type = type;
        this.pattern = pattern;
        this.regexPattern = type == Type.REGEX ? Pattern.compile(pattern) : null;
    }

    public boolean matches(String line) 
    {
        // Match based on type
        if (type == Type.TEXT) 
        {
            return line.contains(pattern); 
            
        } 
        else 
        {
            return regexPattern.matcher(line).find();
        }
    }

    public Mode getMode() 
    { 
        return mode; 
    }

    public Type getType() 
    { 
        return type;
    }

    //For parsing criterion from string

    public static Criterion parse(String line) 
    {
        // "+ t text" or "- r regex"
        String[] parts = line.trim().split(" ", 3); // Split into 3 parts

        if (parts.length != 3) 
        {
            throw new IllegalArgumentException("Invalid criterion format");
        }

        Mode mode = null; // Initialize mode

        if ("+".equals(parts[0])) 
        {
            mode = Mode.INCLUDE;

        } 
        else if ("-".equals(parts[0])) 
        {
            mode = Mode.EXCLUDE;
        }

        Type type = null; // Initialize type

        if ("t".equals(parts[1])) 
        {
            type = Type.TEXT;

        } 
        else if ("r".equals(parts[1])) 
        {
            type = Type.REGEX;
        }

        if (mode == null || type == null || parts[2].isEmpty()) 
        {
            throw new IllegalArgumentException("Invalid criterion format");
        }

        return new Criterion(mode, type, parts[2]);
    }

    public static Criterion defaultCriterion()
    {
        // Default criterion: include all lines
        return new Criterion(Mode.INCLUDE, Type.REGEX, ".*");
    }
}