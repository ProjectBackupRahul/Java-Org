public class StringExamples {
    public static void main(String[] args) {
        String text = "Java Programming";

        System.out.println(text.length());
        System.out.println(text.toUpperCase());
        System.out.println(text.toLowerCase());
        System.out.println(text.indexOf("Programming"));
        System.out.println(text.substring(5));
        System.out.println(text.replace("Java", "Advanced Java"));

        String firstName = "Rahul";
        String lastName = "Kumar";
        System.out.println(firstName.concat(" ").concat(lastName));

        String a = "Java";
        String b = new String("Java");
        System.out.println(a.equals(b));
    }
}
