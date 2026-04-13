
public class Motorcycle extends Vehicle {
    public Motorcycle(String brand, int year) {
        super(brand, year);
    }

    @Override
    public void accelerate() { System.out.println("Motorcycle revs and zooms!"); }
    @Override
    public void stop() { System.out.println("Motorcycle uses hand brakes."); }
    @Override
    public void gas() { System.out.println("Filling up the small tank with premium."); }
}