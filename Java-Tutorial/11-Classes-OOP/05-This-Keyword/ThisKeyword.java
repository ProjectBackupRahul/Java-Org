class Model {
    int modelYear;
    String modelName;

    public Model(String modelName) {
        this(2020, modelName);
    }

    public Model(int modelYear, String modelName) {
        this.modelYear = modelYear;
        this.modelName = modelName;
    }

    public void printInfo() {
        System.out.println(modelYear + " " + modelName);
    }
}

public class ThisKeyword {
    public static void main(String[] args) {
        Model car1 = new Model("Corvette");
        Model car2 = new Model(1969, "Mustang");

        car1.printInfo();
        car2.printInfo();
    }
}
