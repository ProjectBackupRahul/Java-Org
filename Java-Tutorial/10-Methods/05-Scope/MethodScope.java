public class MethodScope {
    public static void main(String[] args) {
        int x = 100;
        System.out.println("Method scope: " + x);

        {
            int y = 20;
            System.out.println("Block scope: " + (x + y));
        }

        for (int i = 0; i < 3; i++) {
            System.out.println("Loop scope: " + i);
        }

        // i and y cannot be used outside their blocks
    }
}
