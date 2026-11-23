package org.ioopm.calculator.ast;

import java.util.HashMap;

public class Constant extends Atom {
    private double value;

    public Constant (double value) {
        this.value = value;
    }

    public double getValue() {
        return this.value;
    }

    public boolean isConstant() {
        return true;
    }

    public String toString() {
        return "" + this.value;
    }

    public boolean equals(Object other) {
        if(other instanceof Constant){
            return this.value == ((Constant) other).value;
        }
        else{
            return false;
        }
    }

    public Constant eval(Environment vars){
        return new Constant(this.value);
    }
}