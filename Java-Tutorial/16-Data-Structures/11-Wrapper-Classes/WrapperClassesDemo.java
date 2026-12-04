import java.util.ArrayList;

public class WrapperClassesDemo {
    public static void main(String[] args) {
        Integer myInt = 5;
        Double myDouble = 5.99;
        Character myChar = 'A';
        Boolean myBoolean = true;

        System.out.println(myInt.intValue());
        System.out.println(myDouble.doubleValue());
        System.out.println(myChar.charValue());
        System.out.println(myBoolean.booleanValue());

        Integer number = 100;
        String text = number.toString();
        System.out.println("String length: " + text.length());

        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(10);
        numbers.add(20);
        System.out.println(numbers);
    }
}
