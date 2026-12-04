public class MathExamples {
    public static void main(String[] args) {
        System.out.println(Math.max(10, 20));
        System.out.println(Math.min(10, 20));
        System.out.println(Math.sqrt(64));
        System.out.println(Math.abs(-25));
        System.out.println(Math.pow(2, 4));
        System.out.println(Math.round(9.6));

        int randomNumber = (int)(Math.random() * 100);
        System.out.println("Random 0-99: " + randomNumber);
    }
}
