package org.ioopm.calculator.ast;

import java.util.HashMap;

public class Log extends Unary {
    
    public Log (SymbolicExpression arg) {
        super(arg);
    }

    public String getName() {
        return "log";
    }

    public boolean equals(Object other) {
        if(other instanceof Log){
            return true;
        }
        else{
            return false;
        }
    }

    public SymbolicExpression eval(Environment vars) {
        SymbolicExpression arg = this.arg.eval(vars);
        if (arg.isConstant()) {
            return new Constant(Math.log10(arg.getValue()));
        } else {
            return new Sin(arg);
        }
    }
}