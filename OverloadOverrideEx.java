class Calculator {
    // Method Overloading (Compile-time polymorphism)
    // Same method name, different parameters
    void calculate(int a, int b) {
        System.out.println("Adding integers: " + (a + b));
    }

    void calculate(double a, double b) {
        System.out.println("Adding doubles: " + (a + b));
    }
}

class AdvancedCalculator extends Calculator {
    // Method Overriding (Runtime polymorphism)
    // Same method signature as parent class, but different behavior
    @Override
    void calculate(int a, int b) {
        System.out.println("Advanced subtraction: " + (a - b));
    }
}

public class OverloadOverrideEx {
    public static void main(String[] args) {
        Calculator simple = new Calculator();
        
        System.out.println("--- Method Overloading ---");
        simple.calculate(10, 20);      // Calls calculate(int, int)
        simple.calculate(10.5, 20.5);  // Calls calculate(double, double)

        System.out.println("\n--- Method Overriding ---");
        Calculator adv = new AdvancedCalculator();
        // Calls the overridden method in AdvancedCalculator at runtime
        adv.calculate(50, 20); 
    }
}
