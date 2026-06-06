// from the below code you can understand constructors overloading as well

class Car{
    String brand;
    String model;
    int year;

    // 1-Parameter Constructor
    Car(String b){
        brand = b;
    }

    // 2-Parameter Constructor
    Car(String b, String m){
        brand = b;
        model = m;
    }

    // 3-Parameter Constructor
    Car(String b, String m, int y){
        brand = b;
        model = m;
        year = y;
    }


}
public class Parameterized_Constructor {
    public static void main(String [] args){
        // creating an object using the 1-Parameter Constructor
        Car c1 = new Car("Toyota");
        System.out.println("Brand: " + c1.brand);

        // creating an object using the 2-Parameter Constructor
        Car c2 = new Car("Toyota", "Camry");
        System.out.println("Brand: " + c2.brand);
        System.out.println("Model: " + c2.model);

        // creating an object using the 3-Parameter Constructor
        Car c3 = new Car("Toyota", "Camry", 2020);
        System.out.println("Brand: " + c3.brand);
        System.out.println("Model: " + c3.model);
        System.out.println("Year: " + c3.year);

    }
}
