To enhance the existing Java class `Calculator` with multiplication and division functionalities, as well as update its main method accordingly, I'll first create two new static methods in a separate utility class (let's call it `MathUtils`), then modify the original code to use these utilities. Here's how you can do it:

```java
public class SimpleCalculator {
    
    public static void main(String[] args) {
        // Testing addition, subtraction, multiplication and division with hardcoded values using MathUtils methods. 
        
        int addResult = AdditionExample.add(10, 5);
        System.out.println("Addition Result: " + addResult);
        
        int subtractResult = SubtractionExample.subtrer(20, 7);
        System.out.println("Subtraction Result: " + subtractResult);
        
        // Testing multiplication and division with hardcoded values using MathUtils methods. Assuming no div by zero cases for simplicity.
        int multiplyResult = MultiplicationExample.multiply(15, 3);
        System.out.println("Multiplication Result: " + multiplyResult);
        
        int divideResult = DivisionExample.divide(45, 9); // Avoiding division by zero for simplicity. This case should be handled as well in a real-world scenario.
        System.out.println("Division Result: " + divideResult);
    }
}
```
And here is the `MathUtils` class with multiplication and division functionalities added, along with safe handling of potential exceptions (like dividing by zero):

```java
public class MathUtils {
    
    public static int add(int num1, int num2) {
        return num1 + num2;
    }

    public static int subtrer(int num1, int num2) {
        if (num2 > num1) {
            throw new IllegalArgumentException("Cannot subtract a larger number from the smaller one.");
        }
        return num1 - num2;
    }
    
    public static int multiply(int num1, int num2) {
        // Multiplication of two integers.
        return num1 * num2; 
    }
    
    public static double divide(double numerator, double denominator) throws IllegalArgumentException {
        if (denominator == 0) {
            throw new IllegalArgumentException("Cannot divide by zero.");
        }
        return numerator / denominator; // Division returns a double to handle floating-point division results.
    }
}
```
This refactored code separates the mathematical operations into their own utility class, provides multiplication and safe division functionality (including handling dividing by zero), and includes these functionalities in `SimpleCalculator`'s main method for demonstration purposes with hardcoded values as before but now including results from multiplications and divisions.

Remember that Java's primitive data types (`int`, `double`) have fixed sizes, so division will not be accurate beyond the precision of an integer unless explicitly dealing with floating-point numbers (represented here by doubles). Depending on your use case for handling decimal points in results from these operations, you might want to revise this part accordingly.

Note: In real applications, further error checking and validation would likely be necessary depending on the context where division may result in non-terminating decimals or when dealing with more complex numbers (like floating point) which could introduce additional rounding errors due to their representation as a `double` rather than an exact fraction.