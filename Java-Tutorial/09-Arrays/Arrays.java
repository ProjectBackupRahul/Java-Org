import java.util.Arrays;

public class Arrays {
    public static void main(String[] args) {
        int[] numbers = {40, 10, 30, 20};

        for (int number : numbers) {
            System.out.println(number);
        }

        Arrays.sort(numbers);
        System.out.println("Sorted: " + Arrays.toString(numbers));

        String[][] grid = {
            {"A", "B"},
            {"C", "D"}
        };

        for (String[] row : grid) {
            for (String value : row) {
                System.out.print(value + " ");
            }
            System.out.println();
        }
    }
}
