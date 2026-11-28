package org.ioopm.calculator.ast;

import java.util.HashMap;

public class Constants {
    public static final HashMap<String, NamedConstant> namedConstants = new HashMap<>();

    static {
        Constants.namedConstants.put("pi", new NamedConstant("pi", Math.PI));
        Constants.namedConstants.put("e",  new NamedConstant("e", Math.E));
        Constants.namedConstants.put("Answer",  new NamedConstant("Answer", 42));
        Constants.namedConstants.put("l",  new NamedConstant("l", (6.022140857 * (10^23))));
         /// TODO: the rest of the constants, go wild!
    }
}