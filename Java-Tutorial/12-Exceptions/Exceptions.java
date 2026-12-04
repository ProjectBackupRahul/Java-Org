import java.util.Scanner;

public class Exceptions {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        try {
            System.out.print("Enter a number: ");
            int number = input.nextInt();
            System.out.println("10 / " + number + " = " + (10 / number));
        } catch (ArithmeticException error) {
            System.out.println("Cannot divide by zero.");
        } catch (Exception error) {
            System.out.println("Invalid input.");
        } finally {
            input.close();
            System.out.println("Program finished.");
        }
    }
}
