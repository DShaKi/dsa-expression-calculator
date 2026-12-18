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
                if (operators.isEmpty() || Helper.isPre(c, operators.peek())) {
                    operators.push(c);
                }
                else {
                    while (!operators.isEmpty() && operators.peek() != '(' && !Helper.isPre(c, operators.peek())) {
                        String combined = Helper.combinePostfix(operators.pop(), operands.pop(), operands.pop());
                        operands.push(combined);
                    }
                    operators.push(c);
                }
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
}
