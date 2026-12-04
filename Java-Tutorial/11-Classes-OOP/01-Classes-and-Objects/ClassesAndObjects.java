class Car {
    int year = 2026;
    String brand = "Toyota";
}

public class ClassesAndObjects {
    public static void main(String[] args) {
        Car car1 = new Car();
        Car car2 = new Car();

        System.out.println(car1.brand + " " + car1.year);
        car2.brand = "Honda";
        System.out.println(car2.brand + " " + car2.year);
    }
}
