public class Recursion {
    static int sum(int k) {
        if (k > 0) {
            return k + sum(k - 1);
        }
        return 0;
    }

    static int rangeSum(int start, int end) {
        if (end > start) {
            return end + rangeSum(start, end - 1);
        }
        return end;
    }

    static void countdown(int n) {
        if (n > 0) {
            System.out.print(n + " ");
            countdown(n - 1);
        }
    }

    static int factorial(int n) {
        if (n > 1) {
            return n * factorial(n - 1);
        }
        return 1;
    }

    public static void main(String[] args) {
        System.out.println("Sum: " + sum(10));
        System.out.println("Range: " + rangeSum(5, 10));
        System.out.print("Countdown: ");
        countdown(5);
        System.out.println();
        System.out.println("Factorial: " + factorial(5));
    }
}
