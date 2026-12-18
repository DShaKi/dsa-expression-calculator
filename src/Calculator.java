package src;

import java.util.Stack;

public class Calculator {
    public static double calculateWithPostfix(String expr) {
        String postfixExpr = Converter.infixToPostfixTokens(expr);
        String[] tokens = postfixExpr.trim().split("\\s+");

        Stack<Double> operands = new Stack<>();
        for (String token : tokens) {
            if (isOperator(token)) {
                double op2 = operands.pop();
                double op1 = operands.pop();

                double result = 0;
                switch (token) {
                    case "+":
                        result = op1 + op2;
                        break;
                    case "-":
                        result = op1 - op2;
                        break;
                    case "*":
                        result = op1 * op2;
                        break;
                    case "/":
                        result = op1 / op2;
                        break;
                    case "^":
                        result = Math.pow(op1, op2);
                        break;
                    
                    default:
                        throw new IllegalArgumentException("Unknown operator.");
                }

                operands.push(result);
            } else {
                operands.push(Double.valueOf(token));
            }
        }

        return operands.pop();
    }

    private static boolean isOperator(String token) {
    return token.equals("+") || token.equals("-") || token.equals("*") || token.equals("/") || token.equals("^");
}
}
