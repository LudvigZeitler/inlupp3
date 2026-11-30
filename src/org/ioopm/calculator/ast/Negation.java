package org.ioopm.calculator.ast;

public class Negation extends Unary {
    
    public Negation (SymbolicExpression arg) {
        super(arg);
    }

    public String getName() {
        return "-";
    }

    public SymbolicExpression getArg() {
        return this.arg;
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
            if(arg instanceof Negation) {
                return ((Negation)arg).getArg();
            }
            return new Negation(arg);
        }
    }
}