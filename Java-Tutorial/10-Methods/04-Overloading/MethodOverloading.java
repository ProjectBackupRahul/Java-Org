public class MethodOverloading {
    static int plusMethod(int x, int y) {
        return x + y;
    }

    static double plusMethod(double x, double y) {
        return x + y;
    }

    public static void main(String[] args) {
        int intResult = plusMethod(8, 5);
        double doubleResult = plusMethod(4.3, 6.26);
        System.out.println("int: " + intResult);
        System.out.println("double: " + doubleResult);
    }
}
