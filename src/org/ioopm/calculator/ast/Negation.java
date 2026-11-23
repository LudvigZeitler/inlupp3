package org.ioopm.calculator.ast;

import java.util.HashMap;

public class Negation extends Unary {
    
    public Negation (SymbolicExpression arg) {
        super(arg);
    }

    public String getName() {
        return "NEG";
    }

    public boolean equals(Object other) {
        if(other instanceof Negation){
            return true;
        }
        else{
            return false;
        }
    }

    public SymbolicExpression eval(Environment vars) {
        SymbolicExpression arg = this.arg.eval(vars);
        if (arg.isConstant()) {
            return new Constant(-(arg.getValue()));
        } else {
            return new Sin(arg);
        }
    }
}