class Attributes {
    String name = "Rahul";
    int age = 25;

    // Static attribute belongs to the class
    static String school = "Java Academy";

    // Final attribute cannot be changed
    final String country = "India";
}

public class ClassAttributes {
    public static void main(String[] args) {
        Attributes person1 = new Attributes();
        Attributes person2 = new Attributes();

        person1.name = "Amit";
        person1.age = 30;

        System.out.println(person1.name + " - " + person1.age);
        System.out.println(person2.name + " - " + person2.age);
        System.out.println(Attributes.school);
        System.out.println(person1.country);
    }
}
