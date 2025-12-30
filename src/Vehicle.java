public abstract class Vehicle {

    protected String brand;
    protected int year;
    protected Driver vehicleDriver;

    public Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
        this.vehicleDriver = null;
    }

    public abstract void startEngine();
    public abstract void stopEngine();

    public void displayInfo() {
        System.out.println("[Vehicle Info]\nBrand: " + brand + ", Year: " + year);
    }
    public void setDriver(Driver vehicleDriver) {
        this.vehicleDriver = vehicleDriver;
    }
    public Driver getDriver() {
        return vehicleDriver;
    }
    public void displayDriverInfo() {
        if (vehicleDriver == null) {
            System.out.println("[Driver Info]\nNo driver assigned.");
        } else {
            vehicleDriver.displayDriverInfo();
        }
    }
}
