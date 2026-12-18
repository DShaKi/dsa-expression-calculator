package src;

import java.util.Stack;
import java.util.List;
import java.util.ArrayList;

public class Converter {
    private static final List<Character> definedOperators = new ArrayList<>(List.of('+', '-', '*', '/', '^'));
    
    public static String infixToPostfix(String expr) {
        Stack<String> operands = new Stack<>();
        Stack<Character> operators = new Stack<>();

        for (Character c : expr.toCharArray()) {
            if (c == ' ') continue;

            if (definedOperators.contains(c)) {
                while (!operators.isEmpty() && operators.peek() != '(' && !Helper.isPre(c, operators.peek())) {
                    String combined = Helper.combinePostfix(operators.pop(), operands.pop(), operands.pop());
                    operands.push(combined);
                }
                operators.push(c);
            } else if (c == '(') {
                operators.push(c);
            } else if (c == ')') {
                while (!operators.isEmpty() && operators.peek() != '(') {
                    String combined = Helper.combinePostfix(operators.pop(), operands.pop(), operands.pop());
                    operands.push(combined);
                }
                operators.pop();
            } else {
                operands.push(String.valueOf(c));
            }
        }
        
        while (!operators.isEmpty()) {
            String combined = Helper.combinePostfix(operators.pop(), operands.pop(), operands.pop());
            operands.push(combined);
        }

        return operands.pop();
    }

    public static String infixToPrefix(String expr) {
        Stack<String> operands = new Stack<>();
        Stack<Character> operators = new Stack<>();

        for (Character c : expr.toCharArray()) {
            if (c == ' ') continue;

            if (definedOperators.contains(c)) {
                if (operators.isEmpty() || Helper.isPre(c, operators.peek())) {
                    operators.push(c);
                }
                else {
                    while (!operators.isEmpty() && operators.peek() != '(' && !Helper.isPre(c, operators.peek())) {
                        String combined = Helper.combinePrefix(operators.pop(), operands.pop(), operands.pop());
                        operands.push(combined);
                    }
                    operators.push(c);
                }
            } else if (c == '(') {
                operators.push(c);
            } else if (c == ')') {
                while (!operators.isEmpty() && operators.peek() != '(') {
                    String combined = Helper.combinePrefix(operators.pop(), operands.pop(), operands.pop());
                    operands.push(combined);
                }
                operators.pop();
            } else {
                operands.push(String.valueOf(c));
            }
        }
        
        while (!operators.isEmpty()) {
            String combined = Helper.combinePrefix(operators.pop(), operands.pop(), operands.pop());
            operands.push(combined);
        }

        return operands.pop();
    }

    // generating space separated postfix for evaluation
    public static String infixToPostfixTokens(String expr) {
        Stack<String> operands = new Stack<>();
        Stack<Character> operators = new Stack<>();
        boolean expectOperand = true; // true when an operand is expeceted

        for (int i = 0; i < expr.length(); i++) {
            char c = expr.charAt(i);
            if (c == ' ') continue;

            // '-' where an operand is expected
            if (c == '-' && expectOperand) {
                int next = i + 1;
                while (next < expr.length() && expr.charAt(next) == ' ') {
                    next++;
                }

                if (next < expr.length() && expr.charAt(next) == '(') {
                    operands.push("0");
                    operators.push('-');
                    expectOperand = true;
                } else {
                    StringBuilder num = new StringBuilder();
                    num.append(c);
                    i = next;
                    while (i < expr.length() && (Character.isDigit(expr.charAt(i)) || expr.charAt(i) == '.')) {
                        num.append(expr.charAt(i));
                        i++;
                    }
                    i--; // step back so the for loop doesn't skip the next character
                    operands.push(num.toString());
                    expectOperand = false;
                }
            } else if (definedOperators.contains(c)) {
                while (!operators.isEmpty() && operators.peek() != '(' && !Helper.isPre(c, operators.peek())) {
                    String combined = Helper.combinePostfixToken(operators.pop(), operands.pop(), operands.pop());
                    operands.push(combined);
                }
                operators.push(c);
                expectOperand = true;
            } else if (c == '(') {
                operators.push(c);
                expectOperand = true;
            } else if (c == ')') {
                while (!operators.isEmpty() && operators.peek() != '(') {
                    String combined = Helper.combinePostfixToken(operators.pop(), operands.pop(), operands.pop());
                    operands.push(combined);
                }
                if (!operators.isEmpty()) {
                    operators.pop();
                }
                expectOperand = false;
            } else {
                StringBuilder num = new StringBuilder();
                while (i < expr.length() && (Character.isDigit(expr.charAt(i)) || expr.charAt(i) == '.')) {
                    num.append(expr.charAt(i));
                    i++;
                }
                i--; // step back so the for loop doesn't skip the next character
                operands.push(num.toString());
                expectOperand = false;
            }
        }

        while (!operators.isEmpty()) {
            String combined = Helper.combinePostfixToken(operators.pop(), operands.pop(), operands.pop());
            operands.push(combined);
        }

        return operands.pop();
    }
}
