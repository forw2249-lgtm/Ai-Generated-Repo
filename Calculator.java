public class Calculator {
    
    public static void main(String[] args) {
        int addResult = AdditionExample.add(10, 5);
        System.out.println("Addition Result: " + addResult); // Expected output: 15
        
        int subtractResult = SubtractionExample.subtract(20, 7);
        System.out.println("Subtraction Result: " + subtractResult); // Expected output: 13 (assuming subtraction is simply num2 - num1)
        
        int multiplyResult = MultiplicationExample.multiply(15, 3);
        System.out.println("Multiplication Result: " + multiplyResult); // Expected output: 45 (assuming multiplication method returns the product of two numbers according to standard definitions in MathUtils class)
        
        int divideResult = DivisionExample.divide(45, 9);
        System.out.println("Division Result: " + divideResult); // Expected output as per provided input and handling within the utilities method itself which should throw an IllegalArgumentException in case of dividing by zero; however, since this is not a possibility with given inputs, no such exception will be thrown here
    }
}
'''Java
public class Calculator {
    
    public static void main(String[] args) {
        int addResult = Add.addition(10, 5); // Using MathUtils's addition method directly without creating a separate example class for demonstration purposes
        
        System.out.println("Addition Result: " + addResult); // Expected output: 15 (assuming standard definition of addition)
        
        int subtractResult = Subtract.subtraction(20, 7); // Using MathUtils's subtraction method directly without creating a separate example class for demonstration purposes
                                                   // Fixed the typo from 'subtrer' to standardized form and assumed num1 - num2 convention
        System.out.println("Subtraction Result: " + subtractResult); // Expected output: 13 (assuming subtraction is simply num2 - num1)
        
        int multiplyResult = Multiply.multiplication(15, 3); // Using MathUtils's multiplication method directly without creating a separate example class for demonstration purposes
                                                     // Assuming standard definition of multiplication where result equals the product of two numbers
        System.out.println("Multiplication Result: " + multiplyResult); // Expected output: 45 (assuming this follows the standard definition provided by MathUtils's method)
        
        int divideResult = Divide.division(45, 9); // Using MathUtils's division method directly without creating a separate example class for demonstration purposes
                                              // Assuming dividing results in an integer as per conventional definitions and that any exception handling is performed within the utilities themselves (e.g., throwing IllegalArgumentException on divide-by-zero)
        System.out.println("Division Result: " + divideResult); // Expected output: 5 with no error message expected, since dividing by zero should not occur based on provided inputs and internal handling within MathUtils's method
   0}