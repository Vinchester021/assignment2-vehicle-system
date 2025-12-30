public class  Car extends Vehicle{

    private int doors;
    private String fuelType;

    public Car(String brand, int year, int doors, String fuelType) {
        super(brand, year);
        this.doors = doors;
        this.fuelType = fuelType;
    }
    public void startEngine() {
        System.out.println("              Engine started\nFuel type: " + fuelType);
    }
    public void stopEngine() {
        System.out.println("              Engine stopped");
    }
}
