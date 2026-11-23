package org.ioopm.calculator.ast;

public abstract class Binary extends SymbolicExpression{
    private SymbolicExpression lhs;
    private SymbolicExpression rhs;

    public Binary (SymbolicExpression lhs, SymbolicExpression rhs) {
        this.lhs = lhs;
        this.rhs = rhs;
    }

    public String toString() {
        String lhsstr = lhs.toString();
        String rhsstr = rhs.toString();

        if(lhs.getPriority() < this.getPriority()) {
            lhsstr = "(" + lhsstr + ")";
        }
        if(rhs.getPriority() < this.getPriority()) {
            rhsstr = "(" + rhsstr + ")";
        }
        
        return lhsstr + " " + this.getName() + " " + rhsstr;
    }
}