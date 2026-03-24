public class MyInfo {
    public static void main(String[] args) {

        Car myCar = new Car();
        myCar.setBrand("Toyota");
        myCar.start();
        myCar.drive();

    }

}

class Vehicle {
    private String brand;

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getBrand() {
        return brand;
    }

    void start() {
        System.out.println(getBrand()+ " Starting...");
    }

}

class Car extends Vehicle {
    void drive() {
        System.out.println(getBrand() + " moving on street");
    }
}


