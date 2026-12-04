class PersonDetails {
    public String name = "John";
    private int age = 30;

    public int getAge() {
        return age;
    }
}

public class Modifiers {
    public static void main(String[] args) {
        PersonDetails person = new PersonDetails();
        System.out.println(person.name);
        System.out.println(person.getAge());

        // person.age is not accessible because it is private
    }
}
