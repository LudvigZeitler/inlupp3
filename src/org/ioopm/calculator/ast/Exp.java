package org.ioopm.calculator.ast;

import java.util.HashMap;

public class Exp extends Unary {
    
    public Exp (SymbolicExpression arg) {
        super(arg);
    }

    public String getName() {
        return "exp";
    }

    public boolean equals(Object other) {
        if(other instanceof Exp){
            return true;
        }
        else{
            return false;
        }
    }

    public SymbolicExpression eval(Environment vars) {
        SymbolicExpression arg = this.arg.eval(vars);
        if (arg.isConstant()) {
            return new Constant(Math.exp(arg.getValue()));
        } else {
            return new Sin(arg);
        }
    }
}