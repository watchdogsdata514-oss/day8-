class MathOperations {
    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }

    double add(double a, double b) {
        return a + b;
    }
}

class Vehicle {
    void start() {
        System.out.println("Vehicle is starting...");
    }
}

class Car extends Vehicle {
    @Override
    void start() {
        System.out.println("Car starts with key ignition.");
    }
}

class Bike extends Vehicle {
    @Override
    void start() {
        System.out.println("Bike starts with kick or button press.");
    }
}

public class PolymorphismTypesEx {
    public static void main(String[] args) {
        System.out.println("--- Compile-time Polymorphism (Method Overloading) ---");
        MathOperations math = new MathOperations();
        System.out.println("Sum of 2 ints: " + math.add(5, 10));
        System.out.println("Sum of 3 ints: " + math.add(5, 10, 15));
        System.out.println("Sum of 2 doubles: " + math.add(5.5, 10.5));

        System.out.println("\n--- Runtime Polymorphism (Method Overriding) ---");
        Vehicle myCar = new Car();
        Vehicle myBike = new Bike();

        myCar.start();
        myBike.start();
    }
}
