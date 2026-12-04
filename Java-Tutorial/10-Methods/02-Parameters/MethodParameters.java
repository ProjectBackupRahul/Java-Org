public class MethodParameters {
    static void printName(String name) {
        System.out.println(name + " Refsnes");
    }

    static void printPerson(String name, int age) {
        System.out.println(name + " is " + age);
    }

    static void checkAge(int age) {
        if (age >= 18) {
            System.out.println("Access granted");
        } else {
            System.out.println("Access denied");
        }
    }

    public static void main(String[] args) {
        printName("Liam");
        printPerson("Jenny", 8);
        checkAge(20);
    }
}
