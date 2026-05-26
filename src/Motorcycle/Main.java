package Motorcycle;

public class Main {

    public static void main(String[] args) {

        Motorcycle bike1 = new Motorcycle(
                "Honda",
                "CBR600RR",
                "Red",
                600,
                2023,
                11799.99);

        Motorcycle bike2 = new Motorcycle(
                "Yamaha",
                "YZF-R1",
                "Blue",
                1000,
                2024,
                18399.99);

        Motorcycle bike3 = new Motorcycle(
                "Kawasaki",
                "Ninja 400",
                "Green",
                399,
                2022,
                5499.99);

        System.out.println("Motorcycle 1");
        System.out.println("Make: " + bike1.getMake());
        System.out.println("Model: " + bike1.getModel());
        System.out.println("Color: " + bike1.getColor());
        System.out.println("Engine Size: " + bike1.getEngineSize());
        System.out.println("Year: " + bike1.getYear());
        System.out.println("Price: $" + bike1.getPrice());

        System.out.println();

        System.out.println("Motorcycle 2");
        System.out.println("Make: " + bike2.getMake());
        System.out.println("Model: " + bike2.getModel());
        System.out.println("Color: " + bike2.getColor());
        System.out.println("Engine Size: " + bike2.getEngineSize());
        System.out.println("Year: " + bike2.getYear());
        System.out.println("Price: $" + bike2.getPrice());

        System.out.println();

        System.out.println("Motorcycle 3");
        System.out.println("Make: " + bike3.getMake());
        System.out.println("Model: " + bike3.getModel());
        System.out.println("Color: " + bike3.getColor());
        System.out.println("Engine Size: " + bike3.getEngineSize());
        System.out.println("Year: " + bike3.getYear());
        System.out.println("Price: $" + bike3.getPrice());
    }
}
