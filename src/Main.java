public class Main {
    public static void main(String[] args) {

        Driver d1 = new Driver("Murat", "LIC-12326");
        Driver d2 = new Driver("Sabina", "LIC-09387");
        Driver d3 = new Driver("Timur", "LIC-00999");
        Driver d4 = new Driver("Nurasyl", "LIC-12950");
        Driver d5 = new Driver("Artem", "LIC-00110");

        Car car = new Car("Lexus", 2023, 4, "Hybrid");
        Motorcycle motorcycle = new Motorcycle("Honda", 2020, false);
        Truck truck = new Truck("Mercedes", 2018, 15.5, 6);

        car.setDriver(d1);
        motorcycle.setDriver(d2);
        truck.setDriver(d1);

        Vehicle[] vehicles = { car, motorcycle, truck };
        for (Vehicle v : vehicles) {
            System.out.println("--------------------------------------------");
            v.startEngine();
            v.displayInfo();
            v.displayDriverInfo();
            v.stopEngine();
        }
    }
}
