package org.ioopm.calculator.ast;

import java.util.HashMap;

public class Cos extends Unary {
    
    public Cos (SymbolicExpression arg) {
        super(arg);
    }

    public String getName() {
        return "cos";
    }

    public boolean equals(Object other) {
        if(other instanceof Cos){
            return true;
        }
        else{
            return false;
        }
    }

    public SymbolicExpression eval(Environment vars) {
        SymbolicExpression arg = this.arg.eval(vars);
        if (arg.isConstant()) {
            return new Constant(Math.cos(arg.getValue()));
        } else {
            return new Sin(arg);
        }
    }
}