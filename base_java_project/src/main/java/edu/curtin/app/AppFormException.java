package edu.curtin.app;

//Custom exception to represent application-specific external errors.

public class AppFormException extends Exception {
    public AppFormException(String msg) 
    {
        super(msg);
    }

    public AppFormException(String msg, Throwable cause) 
    {
        super(msg, cause);
    }
}
