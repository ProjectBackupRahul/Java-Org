import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RegularExpressionsDemo {
    public static void main(String[] args) {
        Pattern pattern = Pattern.compile("w3schools", Pattern.CASE_INSENSITIVE);
        Matcher matcher = pattern.matcher("Visit W3Schools!");

        if (matcher.find()) {
            System.out.println("Match found");
        } else {
            System.out.println("Match not found");
        }

        String text = "My order number is 12345";
        System.out.println("Digits replaced: " + text.replaceAll("\\d", "*"));
    }
}
