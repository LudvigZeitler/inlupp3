import org.ioopm.calculator.ast.*;

public class Test {

    public static void testPrinting(String expected, SymbolicExpression e) {
        if (expected.equals("" + e)) {
            System.out.println("Passed: " + e);
        } else {
            System.out.println("Error: expected '" + expected + "' but got '" + e + "'");
        }
    }

    public static void testEvaluating(double expected, SymbolicExpression e) {
        SymbolicExpression r = e.eval();
        if (r.isConstant() && r.getValue() == expected) {
            System.out.println("Passed: " + e);
        } else {
            System.out.println("Error: expected '" + expected + "' but got '" + e + "'");
        }
    }
    
    public static void main(String[] args) {
       Constant c1 = new Constant(5);
       Constant c2 = new Constant(2);
       Variable v = new Variable("x");
       Addition a = new Addition(c1, v);
       Multiplication m = new Multiplication(a, c2);
       Sin s = new Sin(m);
       

       testPrinting("5.0", c1);
       testPrinting("2.0", c2);
       testPrinting("x", v);
       testPrinting("5.0 + x", a);
       testPrinting("(5.0 + x) * 2.0", m);
       testPrinting("sin((5.0 + x) * 2.0)", s);

    }
}