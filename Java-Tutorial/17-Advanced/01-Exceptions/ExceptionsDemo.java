import java.util.Scanner;

public class ExceptionsDemo {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        try {
            System.out.print("Enter a number: ");
            int number = input.nextInt();
            System.out.println(10 / number);
        } catch (ArithmeticException error) {
            System.out.println("Cannot divide by zero.");
        } catch (Exception error) {
            System.out.println("Invalid input: " + error.getMessage());
        } finally {
            input.close();
        }
    }
}
