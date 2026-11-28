package org.ioopm.calculator.ast;

import java.util.HashMap;

public class Assignment extends Binary {

    public Assignment (SymbolicExpression lhs, SymbolicExpression rhs) {
        super(lhs, rhs);
    }

    public String getName() {
        return "=";
    }

    public int getPriority() {
        return 0;
    }

    public boolean equals(Object other) {
        if(other instanceof Assignment){
            return true;
        }
        else{
            return false;
        }
    }

    public SymbolicExpression eval(Environment vars) {
        SymbolicExpression ls = this.lhs.eval(vars);
        if(this.rhs.isConstant()) {
            throw new IllegalAssignmentException("Error: cannot redefine named constant '" + rhs + "'");
        }
        vars.put((Variable)this.rhs, ls);
        return ls;
    }
}