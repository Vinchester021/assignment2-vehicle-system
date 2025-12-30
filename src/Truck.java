public class Truck extends Vehicle{

    private double capacity;
    private int numAxles;

    public Truck(String brand, int year, double capacity, int numAxles) {
        super(brand, year);
        this.capacity = capacity;
        this.numAxles = numAxles;
    }
    public void startEngine() {
        System.out.println("              Engine started\nCapacity: " + capacity + " tons");
    }
    public void stopEngine() {
        System.out.println("              Engine stopped");
    }
}
