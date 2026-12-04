import java.util.HashMap;

public class HashMapDemo {
    public static void main(String[] args) {
        HashMap<String, String> capitalCities = new HashMap<>();
        capitalCities.put("England", "London");
        capitalCities.put("India", "New Delhi");
        capitalCities.put("Norway", "Oslo");

        System.out.println(capitalCities.get("England"));
        for (String country : capitalCities.keySet()) {
            System.out.println(country + " = " + capitalCities.get(country));
        }

        capitalCities.remove("India");
        System.out.println("Size: " + capitalCities.size());
    }
}
