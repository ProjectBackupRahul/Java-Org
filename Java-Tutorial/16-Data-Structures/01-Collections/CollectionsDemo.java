import java.util.ArrayList;
import java.util.Collection;

public class CollectionsDemo {
    public static void main(String[] args) {
        Collection<String> languages = new ArrayList<>();
        languages.add("Java");
        languages.add("Python");
        languages.add("C++");

        System.out.println(languages);
        System.out.println("Size: " + languages.size());
        System.out.println("Contains Java: " + languages.contains("Java"));
    }
}
