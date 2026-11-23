package org.ioopm.calculator.ast;

import java.util.HashMap;

public class Division extends Binary {

    public Division (SymbolicExpression lhs, SymbolicExpression rhs) {
        super(lhs, rhs);
    }

    public String getName() {
        return "/";
    }

    public int getPriority() {
        return 5;
    }

    public boolean equals(Object other) {
        if(other instanceof Division){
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
            return new Constant((ls.getValue()) / (rs.getValue()));
        } else {
            return new Division(ls, rs);
        }
    }
}