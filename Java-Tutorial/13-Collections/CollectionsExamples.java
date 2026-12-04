import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;

public class CollectionsExamples {
    public static void main(String[] args) {
        ArrayList<String> cars = new ArrayList<>();
        cars.add("Volvo");
        cars.add("BMW");
        System.out.println(cars);

        LinkedList<Integer> numbers = new LinkedList<>();
        numbers.add(10);
        numbers.add(20);
        System.out.println(numbers);

        HashMap<String, Integer> marks = new HashMap<>();
        marks.put("Java", 90);
        marks.put("Python", 85);
        System.out.println(marks);

        HashSet<String> languages = new HashSet<>();
        languages.add("Java");
        languages.add("Java");
        languages.add("Python");
        System.out.println(languages);

        Iterator<String> iterator = cars.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
    }
}
