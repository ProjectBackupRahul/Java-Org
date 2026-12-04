class Car {
    public void fullThrottle() {
        System.out.println("The car is going as fast as it can!");
    }

    public void speed(int maxSpeed) {
        System.out.println("Max speed is: " + maxSpeed);
    }

    static void description() {
        System.out.println("A car has attributes and methods.");
    }
}

public class ClassMethods {
    public static void main(String[] args) {
        Car myCar = new Car();
        myCar.fullThrottle();
        myCar.speed(200);
        Car.description();
    }
}
