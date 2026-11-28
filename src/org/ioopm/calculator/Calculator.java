package org.ioopm.calculator;

import java.io.IOException;

import org.ioopm.calculator.ast.*;
import org.ioopm.calculator.parser.*;

public class Calculator {
    public static void main(String[] args) {
        final CalculatorParser parser = new CalculatorParser();
        final Environment env = new Environment();


        int totalExpressions = 0;
        int successfullyEvaluated = 0;
        int fullyEvaluated = 0;

        System.out.println("Welcome to our Symbolic Calculator!");

        while(true) {
            Environment backup = new Environment();
            backup.putAll(env);

            System.out.println("? ");
            String input = System.console().readLine();

            try {
                SymbolicExpression symb = parser.parse(input,env);

                if(symb.isCommand()) {

                    if(symb instanceof Quit) {
                        break;
                    } else if (symb instanceof Vars) {
                        System.out.println(env);
                    } else if (symb instanceof Clear) {
                        env.clear();
                    }

                } else {
                    totalExpressions++;
                    SymbolicExpression ans = symb.eval(env);

                    successfullyEvaluated++;

                    if(ans.isConstant()) {
                        fullyEvaluated++;
                    }

                    env.put(new Variable("ans"), ans);
                    System.out.println("" + ans);
                }
            } catch (SyntaxErrorException | IllegalArgumentException | IllegalAssignmentException e) {

                env.clear();
                env.putAll(backup);
                System.out.println(e.getMessage());

            } catch (IOException e) {

                System.out.println("IOException occurred, try again!");

            } catch (RuntimeException e) {

                System.out.println("Implementation error: " + e.getMessage());
                break;

            }
        }

        System.out.println("Expressions entered: " + totalExpressions);
        System.out.println("Successfully evaluated: " + successfullyEvaluated);
        System.out.println("Fully evaluated: " + fullyEvaluated);
        System.out.println("Thank you for using our Symbolic Calculator!");

    }
}
