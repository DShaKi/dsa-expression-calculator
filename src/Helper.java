package src;

public class Helper {
    static boolean isPre(Character op2, Character op1) {
        int p1 = 0;
        int p2 = 0;
        switch (op1) {
            case '^':
                p1 = 3;
                break;
            case '*', '/':
                p1 = 2;
                break;
            case '+', '-':
                p1 = 1;
                break;
        }
        switch (op2) {
            case '^':
                p2 = 3;
                break;
            case '*', '/':
                p2 = 2;
                break;
            case '+', '-':
                p2 = 1;
                break;
        }

        if (op2 == '(') return true;
        if (op1 == '^' && op2 == '^') return true;

        return p2 > p1;
    }

    static String combinePrefix(Character op, String op2, String op1) {
        return String.valueOf(op) + op1 + op2;
    }

    static String combinePostfix(Character op, String op2, String op1) {
        return op1 + op2 + String.valueOf(op);
    }

    static String combinePostfixToken(Character op, String op2, String op1) {
        return op1 + " " + op2 + " " + String.valueOf(op);
    }
}
