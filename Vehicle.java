public abstract class Vehicle {
    private String brand;
    private int year;
    protected double currentSpeed;

    
    public Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
        this.currentSpeed = 0.0;
    }

    
    public abstract void accelerate();
    public abstract void stop();
    public abstract void gas();

    
    public void displayInfo() {
        System.out.println("Vehicle: " + year + " " + brand);
    }    
}