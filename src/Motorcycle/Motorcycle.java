/**
 * Project: Motorcycle Lab
 * Purpose Details: Demonstrates motorcycle objects using classes.
 * Course: IST 242
 * Author: Alexander Hurtak
 * Date Developed: 05/24/2026
 * Last Date Changed: 05/24/2026
 * Rev:
 */

package Motorcycle;

public class Motorcycle {

    // Motorcycle information
    private String make;
    private String model;
    private String color;
    private int year;
    private int engineSize;
    private double price;

    // Extra classes
    private Engine engine;
    private Wheel frontWheel;

    // Constructor
    public Motorcycle(String make, String model, String color,
                      int year, int engineSize, double price) {

        this.make = make;
        this.model = model;
        this.color = color;
        this.year = year;
        this.engineSize = engineSize;
        this.price = price;

        // Create engine and wheel objects
        this.engine = new Engine("4-Stroke", 120);
        this.frontWheel = new Wheel(17);
    }

    // Getters
    public String getMake() {
        return make;
    }

    public String getModel() {
        return model;
    }

    public String getColor() {
        return color;
    }

    public int getYear() {
        return year;
    }

    public int getEngineSize() {
        return engineSize;
    }

    public double getPrice() {
        return price;
    }

    public Engine getEngine() {
        return engine;
    }

    public Wheel getFrontWheel() {
        return frontWheel;
    }

    // Setters
    public void setMake(String make) {
        this.make = make;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public void setEngineSize(int engineSize) {
        this.engineSize = engineSize;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    // Methods
    public void start() {
        System.out.println("Motorcycle started!");
    }

    public void stop() {
        System.out.println("Motorcycle stopped.");
    }
}

/**
 * Engine class
 */
class Engine {

    private String type;
    private int horsepower;

    public Engine(String type, int horsepower) {
        this.type = type;
        this.horsepower = horsepower;
    }

    public String getType() {
        return type;
    }

    public int getHorsepower() {
        return horsepower;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setHorsepower(int horsepower) {
        this.horsepower = horsepower;
    }
}

/**
 * Wheel class
 */
class Wheel {

    private int size;

    public Wheel(int size) {
        this.size = size;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }
}