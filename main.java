public class main {
    public static void main(String[] args) {
        
        Sedan myCar = new Sedan("Toyota", 2024);
        
        myCar.displayInfo();

        
        myCar.accelerate(); 

        
        myCar.accelerate(20); 

        myCar.stop();
    }
}