public class SportsCar extends Vehicle implements Automobile {
    public SportsCar(String brand, int year) {
        super(brand, year);
    }

    @Override public void accelerate() { System.out.println("Sedan accelerates smoothly."); }
    @Override public void stop() { System.out.println("Sedan stops at the light."); }
    @Override public void gas() { System.out.println("Filling with regular unleaded."); }
    
    
    @Override public void drive() { System.out.println("Driving the sedan to work."); }
    @Override public void reverse() { System.out.println("Sedan reversing with camera help."); }


    public void accelerate(int speedIncrement) {
        System.out.println("Sedan speeds up by " + speedIncrement + " km/h.");
    }

}