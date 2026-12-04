class Person {
    private String name;

    Person(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void introduce() {
        System.out.println("My name is " + name);
    }
}

class Employee extends Person {
    private int salary;

    Employee(String name, int salary) {
        super(name);
        this.salary = salary;
    }

    @Override
    public void introduce() {
        System.out.println("I am " + getName() + " and my salary is " + salary);
    }
}

public class ClassesAndObjects {
    public static void main(String[] args) {
        Person person = new Person("Rahul");
        person.introduce();

        Person employee = new Employee("Amit", 50000);
        employee.introduce();
    }
}
