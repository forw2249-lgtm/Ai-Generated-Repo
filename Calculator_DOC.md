```java
public class SimpleCalculator {
    
    public static void main(String[] args) {
        int addResult = AdditionExample.add(10, 5);
        System.out.println("Addition Result: " + addResult); // Outputs: Addition Result: 15
        
        int subtractResult = SubtractionExample.subtrer(20, 7);
        System.out.println("Subtraction Result: " + subtractResult); // Outputs: Subtraction Result: 13
    }
}

public class AdditionExample {
    
    public static int add(int num1, int num2) {
        return num1 + num2;
    }
}

public class SubtractionExample {
    
    public static int subtrer(int num1, int num2) {
        if (num2 > num1) {
            throw new IllegalArgumentException("Cannot subtract a larger number from the smaller one.");
        }
        return num1 - num2;
    }
}
```
This Java code contains three classes: `SimpleCalculator`, which is the entry point, and two utility classes for addition (`AdditionExample`) and subtraction (`SubtractionExample`). The main method tests these operations with hardcoded numbers.