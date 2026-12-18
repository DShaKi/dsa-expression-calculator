package src;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Hello, Welcome to the Calculator.");
        
        while (true) {
            System.out.println("\n Choose an option");
            System.out.println("1. Convert Infix to Prefix & Postfix (symbolic expressions)");
            System.out.println("2. Calculate an Infix expression");
            System.out.println("3. Exit");
            
            System.out.println("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 3) {
                System.out.println("Goodbye. Thanks fo choosing us.");
                break;
            }
            
            String expr;
            switch (choice) {
                case 1:
                    System.out.println("Please enter your desired symbolic expression: ");
                    expr = sc.nextLine();
                    System.out.println("The prefix expression is: " + Converter.infixToPrefix(expr));
                    System.out.println("The postfix expression is: " + Converter.infixToPostfix(expr));
                    break;
                case 2:
                    System.out.println("Please enter your desired numeric expression (Seprated by spaces): ");
                    expr = sc.nextLine();
                    System.out.println("The result is: " + Calculator.calculateWithPostfix(expr));
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }

        }
        
        sc.close();
    }
}