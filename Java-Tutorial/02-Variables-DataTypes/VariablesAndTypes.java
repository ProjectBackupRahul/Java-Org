public class VariablesAndTypes {
    public static void main(String[] args) {
        // Primitive types
        byte smallNumber = 127;
        short shortNumber = 32000;
        int age = 25;
        long population = 8_000_000_000L;
        float price = 19.99f;
        double pi = 3.14159;
        char initial = 'A';
        boolean isJavaFun = true;
        String name = "Rahul";

        System.out.println(smallNumber);
        System.out.println(shortNumber);
        System.out.println(age);
        System.out.println(population);
        System.out.println(price);
        System.out.println(pi);
        System.out.println(initial);
        System.out.println(isJavaFun);
        System.out.println(name);

        // Type casting
        int integerValue = (int) 9.78;
        double doubleValue = integerValue;
        System.out.println(integerValue + " " + doubleValue);
    }
}
