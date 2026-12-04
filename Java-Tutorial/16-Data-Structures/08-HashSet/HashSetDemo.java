import java.util.HashSet;

public class HashSetDemo {
    public static void main(String[] args) {
        HashSet<String> cars = new HashSet<>();
        cars.add("Volvo");
        cars.add("BMW");
        cars.add("Ford");
        cars.add("BMW");

        System.out.println(cars);
        System.out.println("Contains Volvo: " + cars.contains("Volvo"));

        cars.remove("Ford");
        for (String car : cars) {
            System.out.println(car);
        }
    }
}
