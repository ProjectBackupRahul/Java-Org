public class Methods {
    static void printMessage(String message) {
        System.out.println(message);
    }

    static int add(int a, int b) {
        return a + b;
    }

    static double add(double a, double b) {
        return a + b;
    }

    static int sum(int... numbers) {
        int total = 0;
        for (int number : numbers) {
            total += number;
        }
        return total;
    }

    public static void main(String[] args) {
        printMessage("Methods are reusable blocks of code.");
        System.out.println(add(10, 20));
        System.out.println(add(2.5, 3.5));
        System.out.println(sum(1, 2, 3, 4, 5));
    }
}
