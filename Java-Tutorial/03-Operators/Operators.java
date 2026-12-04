public class Operators {
    public static void main(String[] args) {
        int a = 10;
        int b = 3;

        System.out.println(a + b); // Arithmetic
        System.out.println(a - b);
        System.out.println(a * b);
        System.out.println(a / b);
        System.out.println(a % b);

        a += 5; // Assignment
        System.out.println(a);

        System.out.println(a > b); // Comparison
        System.out.println(a == b);

        boolean bothTrue = (a > b) && (b > 0); // Logical
        boolean eitherTrue = (a < b) || (b > 0);
        System.out.println(bothTrue);
        System.out.println(eitherTrue);
        System.out.println(!bothTrue);
    }
}
