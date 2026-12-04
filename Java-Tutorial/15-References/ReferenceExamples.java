import java.util.ArrayList;

public class ReferenceExamples {
    public static void main(String[] args) {
        // String methods
        String text = "Java";
        System.out.println(text.length());
        System.out.println(text.charAt(0));

        // ArrayList methods
        ArrayList<String> list = new ArrayList<>();
        list.add("First");
        list.add("Second");
        list.set(1, "Updated");
        list.remove(0);
        System.out.println(list);

        // Math methods
        System.out.println(Math.sqrt(25));

        // Array methods
        int[] values = {3, 1, 2};
        java.util.Arrays.sort(values);
        System.out.println(java.util.Arrays.toString(values));

        // Output methods
        System.out.printf("Formatted number: %d%n", 100);
    }
}
