import java.util.ArrayList;
import java.util.Collections;

public class AlgorithmsDemo {
    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>();
        for (int i = 20; i >= 1; i -= 3) {
            numbers.add(i);
        }

        Collections.sort(numbers);
        System.out.println("Sorted: " + numbers);
        System.out.println("Minimum: " + Collections.min(numbers));
        System.out.println("Maximum: " + Collections.max(numbers));
    }
}
