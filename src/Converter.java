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

    // generating space separeted postfix for evaluation
    public static String infixToPostfixTokens(String expr) {
        Stack<String> operands = new Stack<>();
        Stack<Character> operators = new Stack<>();

        for (int i = 0; i < expr.length(); i++) {
            char c = expr.charAt(i);
            if (c == ' ') continue;

            if (definedOperators.contains(c)) {
                while (!operators.isEmpty() && operators.peek() != '(' && !Helper.isPre(c, operators.peek())) {
                    String combined = Helper.combinePostfixToken(operators.pop(), operands.pop(), operands.pop());
                    operands.push(combined);
                }
                operators.push(c);
            } else if (c == '(') {
                operators.push(c);
            } else if (c == ')') {
                while (!operators.isEmpty() && operators.peek() != '(') {
                    String combined = Helper.combinePostfixToken(operators.pop(), operands.pop(), operands.pop());
                    operands.push(combined);
                }
                operators.pop();
            } else {
                StringBuilder num = new StringBuilder();
                while (i < expr.length() && (Character.isDigit(expr.charAt(i)) || expr.charAt(i) == '.')) {
                    num.append(expr.charAt(i));
                    i++;
                }
                i--; // step back so the for doesn't skip the next character
                operands.push(num.toString());
            }
        }

        while (!operators.isEmpty()) {
            String combined = Helper.combinePostfixToken(operators.pop(), operands.pop(), operands.pop());
            operands.push(combined);
        }

        return operands.pop();
    }
}
