public class Driver{

    private String name;
    private String licenseNumber;

    public Driver(String name, String licenseNumber){
        this.name = name;
        this.licenseNumber = licenseNumber;
    }
    public void displayDriverInfo(){
        System.out.println("[Drive]\nName: " + name + ", License: " + licenseNumber);
    }
}
