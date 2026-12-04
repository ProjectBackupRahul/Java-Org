import java.util.Optional;

public class OptionalDemo {
    public static void main(String[] args) {
        Optional<String> name = Optional.of("Rahul");
        System.out.println(name.isPresent());
        System.out.println(name.orElse("Unknown"));

        Optional<String> emptyName = Optional.empty();
        System.out.println(emptyName.isPresent());
        System.out.println(emptyName.orElse("Unknown"));
    }
}
