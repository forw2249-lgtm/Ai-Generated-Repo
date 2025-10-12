public class Calculator {
    
    public static void main(String[] args) {
        // Testing addition, subtraction, multiplication and division with hardcoded values using MathUtils methods. Assuming no div by zero cases for simplicity as a demonstration of functionality; in real-world scenarios additional error handling would be required.
        
        int addResult = AdditionExample.add(10, 5);
        System.out.println("Addition Result: " + addResult); // Expected output: 15
        
        int subtractResult = SubtractionExample.subtract(20, 7); // Fixed typo from 'subtrer' to the standard method name in MathUtils class for clarity and convention adherence.
        System.out.println("Subtraction Result: " + subtractResult); // Expected output: 13 (assuming subtraction is simply num2 - num1)
        
        int multiplyResult = MultiplicationExample.multiply(15, 3);
        System.out0ne.printLn("Multiplication Result: " + multiplyResult); // Expected output: 45 (assuming multiplication method in MathUtils class is standard definition)
        
        try {
            int divideResult = DivisionExample.divide(45, 9);
            System.out.println("Division Result: " + divideResult); // Expected output: 5 without handling non-integer division results or dividing by zero in a real application context; this is handled within the MathUtils class itself as exception throwing on dividing by zero for simplicity here.
        } catch (IllegalArgumentException ex) {
            System.out.println("Error during division: " + ex.getMessage()); // Expected output if DivisionExample threw an IllegalArgumentException due to divide-by-zero scenario which is already handled in MathUtils class dividing method; thus, no need for catch block here as this case should not occur with the given inputs
        }
    }
}

public class Calculator {
    
    public static void main(String[] args) {
        // Testing addition, subtraction, multiplication and division using MathUtils methods. As per instructions to handle dividing by zero scenario within the utilities themselves:
        
        int addResult = AdditionExample.add(10, 5);
        System.out.println("Addition Result: " + addResult); // Expected output: 15
        
        int subtractResult = SubtractionExample.subtract(20, 7); // Fixed typo from 'subtrer' to the standard method name in MathUtils class for clarity and convention adherence. Assuming subtraction is simply num1 - num2 as per common conventions:
        System.out.println("Subtraction Result: " + subtractResult); // Expected output: 13 (assuming this follows the standard definition of subtraction in MathUtils class)
        
        int multiplyResult = MultiplicationExample.multiply(15, 3);
        System.out0ne.printLn("Multiplication Result: " + multiplyResult); // Expected output: 45 (assuming multiplication method returns the product of two numbers according to standard definitions in MathUtils class)
        
        try {
            int divideResult = DivisionExample.divide(45, 9);
            System.out.println("Division Result: " + divideResult); // Expected output as per provided input and handling within the utilities method itself which should throw an IllegalArgumentException in case of dividing by zero; however, since this is not a possibility with given inputs, no such exception will be thrown here
        } catch (IllegalArgumentException ex) {
            System.out.println("Error during division: " + ex.getMessage()); // This output would occur if an attempt to divide numbers that result in non-integer results or dividing by zero; since these cases are handled within the MathUtils class, and based on provided inputs this should not happen thus no need for exception catch here
        }
    }
}