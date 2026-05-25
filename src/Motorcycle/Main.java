package Motorcycle;

public class Main {
    public static void main(String[] args) {

        Motorcycle bike1 = new Motorcycle(
                "Honda", "CBR600RR", 2023,
                600, "Red", 11799.99);

        Motorcycle bike2 = new Motorcycle(
                "Yamaha", "YZF-R1", 2024,
                1000, "Blue", 18399.99);

        Motorcycle bike3 = new Motorcycle(
                "Kawasaki", "Ninja 400", 2022,
                399, "Green", 5499.99);

        System.out.println("Motorcycle 1");
        System.out.println("Make: " + bike1.getMake());
        System.out.println("Model: " + bike1.getModel());
        System.out.println("Year: " + bike1.getYear());
        System.out.println("Engine Size: " + bike1.getEngineSize());
        System.out.println("Color: " + bike1.getColor());
        System.out.println("Price: $" + bike1.getPrice());
    }
}
