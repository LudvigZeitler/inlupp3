package org.ioopm.calculator.ast;

import java.util.HashMap;

public class Addition extends Binary {

    public Addition (SymbolicExpression lhs, SymbolicExpression rhs) {
        super(lhs, rhs);
    }

    public String getName() {
        return "+";
    }

    public int getPriority() {
        return 2;
    }

    public boolean equals(Object other) {
        if(other instanceof Addition){
            return true;
        }
        else{
            return false;
        }
    }

    public SymbolicExpression eval(Environment vars) {
        SymbolicExpression ls = this.lhs.eval(vars);
        SymbolicExpression rs = this.rhs.eval(vars);
        if (ls.isConstant() && rs.isConstant()) {
            return new Constant((ls.getValue()) + (rs.getValue()));
        } else {
            return new Addition(ls, rs);
        }
    }
}