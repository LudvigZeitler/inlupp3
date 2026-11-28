import org.ioopm.calculator.ast.*;


public class Test {

    public static void testPrinting(String expected, SymbolicExpression e) {
        if (expected.equals("" + e)) {
            System.out.println("Passed: " + e);
        } else {
            System.out.println("Error: expected '" + expected + "' but got '" + e + "'");
        }
    }

    public static void testEvaluating(SymbolicExpression expected, SymbolicExpression e, Environment vars) {
        SymbolicExpression r = e.eval(vars);
        if (r.equals(expected)) {
            System.out.println("Passed: " + r);
        } else {
            System.out.println("Error: expected '" + expected.eval(vars) + "' but got '" + r + "'");
        }
    }
    
    public static void main(String[] args) {

       Environment vars = new Environment();

       Constant c1 = new Constant(5);
       Constant c2 = new Constant(2);
       Variable v = new Variable("x");

       Addition a2 = new Addition(c1, c2);
       Assignment v1 = new Assignment(a2, v);
       Addition a = new Addition(c1, v);

       Multiplication m = new Multiplication(a, c2);
       Sin s = new Sin(m);

       Constant c3 = new Constant(5);
       Addition a1 = new Addition(c3, v);
       Constant s1 = new Constant(Math.sin(24));
       Constant c4 = new Constant(7);

       Constant c5 = new Constant(12);   

       testPrinting("5.0", c1);
       testPrinting("2.0", c2);
       testPrinting("x", v);
       testPrinting("5.0 + x", a);
       testPrinting("(5.0 + x) * 2.0", m);
       testPrinting("sin((5.0 + x) * 2.0)", s);

       testEvaluating(c3, c1, vars);
       testEvaluating(c1, c3, vars);
       testEvaluating(c1, c2, vars);
       testEvaluating(a, a1, vars);
       testEvaluating(c4, v1, vars);
       testEvaluating(c5, a1, vars);
       

    //    testEvaluating("5.0 + x", a);
    //    testEvaluating("(5.0 + x) * 2.0", m);
       testEvaluating(s1, s, vars);
       testEvaluating(c4, a2, vars);

       testPrinting("Answer", Constants.namedConstants.get("Answer"));
       NamedConstant c6 = Constants.namedConstants.get("Answer");
       Addition a3 = new Addition(c6, c6);
       Constant c7 = new Constant(84);
       testEvaluating(c7, a3, vars);
    }
}