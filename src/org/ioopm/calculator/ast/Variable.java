package org.ioopm.calculator.ast;

import java.util.HashMap;

public class Variable extends Atom {
    private String identifier;

    public Variable (String identifier) {
        this.identifier = identifier;
    }

    public String toString() {
        return this.identifier;
    }

    public boolean equals(Object other){
         if(other instanceof Variable){
            return this.identifier.equals(((Variable) other).identifier);
        }
        else{
            return false;
        }
    }

    public int hashCode() {
        return this.identifier.hashCode();
    }
    
    public SymbolicExpression eval(Environment vars){
        SymbolicExpression symb = vars.get(this);
        if (symb == null){
            return new Variable(this.identifier);
        }
        else{
            return symb;
        }
    }
}