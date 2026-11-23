package org.ioopm.calculator.ast;

public abstract class Unary extends SymbolicExpression {
    private SymbolicExpression arg;

    public Unary (SymbolicExpression arg) {
        this.arg = arg;
    }
    
    public int getPriority() {
        return 8;
    }

    public String toString() {
        return this.getName() + "(" + this.arg.toString() + ")"; 
    }
}

