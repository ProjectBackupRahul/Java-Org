import java.util.ArrayList;
import java.util.List;

public class ListDemo {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>();
        names.add("Rahul");
        names.add("Amit");

        names.add(1, "Anita");
        names.set(0, "Ravi");
        names.remove("Amit");

        System.out.println(names);
        System.out.println("First: " + names.get(0));
        System.out.println("Size: " + names.size());
    }
}
