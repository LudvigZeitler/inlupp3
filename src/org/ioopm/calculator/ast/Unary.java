package org.ioopm.calculator.ast;

public abstract class Unary extends SymbolicExpression {
    protected SymbolicExpression arg;

    public Unary (SymbolicExpression arg) {
        this.arg = arg;
    }
    
    public int getPriority() {
        return 8;
    }

    public String toString() {
        return this.getName() + "(" + this.arg.toString() + ")"; 
    }

    public boolean equals(Object other) {
        if(other instanceof Unary){
            return this.equals((Unary) other) && this.arg.equals(((Unary) other).arg);
        }
        else{
            return false;
        }
    }

}

