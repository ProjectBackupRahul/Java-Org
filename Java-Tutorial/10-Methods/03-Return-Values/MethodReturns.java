public class MethodReturns {
    static int add(int x, int y) {
        return x + y;
    }

    static int doubleGame(int x) {
        return x * 2;
    }

    public static void main(String[] args) {
        int result = add(5, 3);
        System.out.println(result);

        for (int i = 1; i <= 5; i++) {
            System.out.println("Double of " + i + " is " + doubleGame(i));
        }
    }
}
