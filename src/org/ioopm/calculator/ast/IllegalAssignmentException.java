package org.ioopm.calculator.ast;

public class IllegalAssignmentException extends RuntimeException {
    
    public IllegalAssignmentException(String messageString) {
        super(messageString);
    }
}