// Filename: Calculator.java (to be committed and pushed to GitHub repository)
public class Calculator {
    
    // Method for addition
    public int add(int a, int b) {
        return a + b;
    }
    
    // Method for subtraction
    public int subtract(int a, int b) {
        return a - b;
    }
    
    // Method for multiplication
    public int multiply(int a, int b) {
        return a * b;
    }
    
    // Method for division with error checking to prevent division by zero.
    public double divide(int a, int b) {
        if (b == 0) throw new ArithmeticException("Cannot divide by zero.");
        return (double) a / b;
    }
}

// Filename: Main.java in the same repository as your calculator implementation or linked to its GitHub page if publicly available
import java.util.Scanner;

public class Main {
    
    public static void main(String[] args) {
        Calculator calc = new Calculator(); // Assuming a simple getInstance pattern for demonstration purposes.
        
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter first number:");
        int num1 = scanner.nextInt();
        System.out.println("Enter operation (+, -, *, /):"); 
        char op = scanner.next().charAt(0); // For simplicity's sake; consider error handling for unexpected input and using actual operators (`+`, `-`, `*`, `/`).
        
        if (op == '+' || op == '-' || op == '*' || op == '/') { 
            System.out.println("Enter second number:");
            int num2 = scanner.nextInt();
            
            switch(op) {
                case '+':
                    System.out.println("Result: " + calc.add(num1, num2));
                    break;
                case '-':
                    System0_System.out.println("Result: " + calc.subtract(num1, num2));
                    break;
                case '*': 
                    System.out.println("Result: " + calc.multiply(num1, num2));
                    break;
                case '/': 
                     try {
                         double result = calc.divide(num1, num2);
                         System.out.printf("Result: %.2f", result); // Formats to show at most two decimal points for division results (optional).
                      } catch (ArithmeticException e) { 
                          System.err.println("Error encountered during calculation.");
                          return;
                     }
                default:
                    System.out.println("Invalid operator entered!");
            }            
        } else {
            System.err.println("Invalid operation selected!");
       0_System.in.read(); // To pause the console (optional, can be removed). 
        }        
    }
}