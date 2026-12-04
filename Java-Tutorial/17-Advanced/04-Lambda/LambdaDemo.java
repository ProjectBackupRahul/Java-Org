import java.util.ArrayList;
import java.util.function.Consumer;

interface StringFunction {
    String run(String value);
}

public class LambdaDemo {
    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(5);
        numbers.add(9);
        numbers.add(8);

        Consumer<Integer> method = number -> System.out.println(number);
        numbers.forEach(method);

        StringFunction exclaim = value -> value + "!";
        StringFunction ask = value -> value + "?";
        printFormatted("Hello", exclaim);
        printFormatted("Hello", ask);
    }

    static void printFormatted(String value, StringFunction format) {
        System.out.println(format.run(value));
    }
}
