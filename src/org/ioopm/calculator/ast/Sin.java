package org.ioopm.calculator.ast;

import java.util.HashMap;

public class Sin extends Unary {
    
    public Sin (SymbolicExpression arg) {
        super(arg);
    }

    public String getName() {
        return "sin";
    }

    public boolean equals(Object other) {
        if(other instanceof Sin){
            return true;
        }
        else{
            return false;
        }
    }

    public SymbolicExpression eval(Environment vars) {
        SymbolicExpression arg = this.arg.eval(vars);
        if (arg.isConstant()) {
            return new Constant(Math.sin(arg.getValue()));
        } else {
            return new Sin(arg);
        }
    }
}