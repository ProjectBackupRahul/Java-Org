class MainCar {
    int modelYear;
    String modelName;

    public MainCar() {
        modelYear = 2026;
        modelName = "Default Model";
    }

    public MainCar(int year, String name) {
        modelYear = year;
        modelName = name;
    }

    public void printInfo() {
        System.out.println(modelYear + " " + modelName);
    }
}

public class Constructors {
    public static void main(String[] args) {
        MainCar car1 = new MainCar();
        MainCar car2 = new MainCar(1969, "Mustang");

        car1.printInfo();
        car2.printInfo();
    }
}
