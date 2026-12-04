import java.util.LinkedList;

public class LinkedListDemo {
    public static void main(String[] args) {
        LinkedList<String> cars = new LinkedList<>();
        cars.add("Volvo");
        cars.add("BMW");
        cars.add("Ford");

        cars.addFirst("Mazda");
        cars.addLast("Honda");
        System.out.println(cars.getFirst());
        System.out.println(cars.getLast());
        cars.removeFirst();
        cars.removeLast();
        System.out.println(cars);
    }
}
