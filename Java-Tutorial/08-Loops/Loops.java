public class Loops {
    public static void main(String[] args) {
        int i = 1;
        while (i <= 3) {
            System.out.println("while: " + i);
            i++;
        }

        i = 1;
        do {
            System.out.println("do-while: " + i);
            i++;
        } while (i <= 3);

        for (int j = 1; j <= 5; j++) {
            if (j == 3) {
                continue;
            }
            System.out.println("for: " + j);
        }

        String[] names = {"Ram", "Shyam", "Rahul"};
        for (String name : names) {
            System.out.println("name: " + name);
        }
    }
}
