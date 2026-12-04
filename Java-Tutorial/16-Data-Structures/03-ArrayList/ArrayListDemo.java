import java.util.ArrayList;
import java.util.Collections;

public class ArrayListDemo {
    public static void main(String[] args) {
        ArrayList<String> cars = new ArrayList<>();
        cars.add("Volvo");
        cars.add("BMW");
        cars.add("Ford");

        cars.add(0, "Mazda");
        System.out.println(cars.get(0));
        cars.set(0, "Opel");
        cars.remove(1);

        for (String car : cars) {
            System.out.println(car);
        }

        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(33);
        numbers.add(15);
        numbers.add(20);
        Collections.sort(numbers);
        System.out.println(numbers);
    }
}
