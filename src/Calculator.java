package src;

import java.util.Stack;

public class Calculator {
    public static double calculateWithPostfix(String expr) {
        String postfixExpr = Converter.infixToPostfix(expr);

        Stack<Double> operands = new Stack<>();
        for (Character c : postfixExpr.toCharArray()) {
            if (Character.isDigit(c)) {
                operands.push((double) (c - '0'));
            } else {
                double op2 = operands.pop();
                double op1 = operands.pop();

                double result = 0;
                switch (c) {
                    case '+':
                        result = op1 + op2;
                        break;
                    case '-':
                        result = op1 - op2;
                        break;
                    case '*':
                        result = op1 * op2;
                        break;
                    case '/':
                        result = op1 / op2;
                        break;
                    case '^':
                        result = Math.pow(op1, op2);
                        break;
                    
                    default:
                        throw new IllegalArgumentException("Unknown operator.");
                }

                operands.push(result);
            }
        }

        return operands.pop();
    }
}
