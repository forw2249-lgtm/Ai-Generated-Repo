public class SimpleCalculator {
    
    public static void main(String[] args) {
        // Testing addition and subtraction with hardcoded values. 
        
        int addResult = AdditionExample.add(10, 5);
        System.out.println("Addition Result: " + addResult);
        
        int subtractResult = SubtractionExample.subtner(20, 7);
        System.out.println("Subtraction Result: " + subtractResult);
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