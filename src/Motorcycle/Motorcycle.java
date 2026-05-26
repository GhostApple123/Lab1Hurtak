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
    /**
     * The motorcycle make.
     */
    private String make;

    /**
     * The motorcycle model.
     */
    private String model;

    /**
     * The motorcycle color.
     */
    private String color;

    /**
     * The motorcycle engine size in CC.
     */
    private int engineSize;

    /**
     * The motorcycle year.
     */
    private int year;

    /**
     * The motorcycle price.
     */
    private double price;

    /**
     * Creates a Motorcycle object.
     *
     * @param make The motorcycle manufacturer.
     * @param model The motorcycle model.
     * @param color The motorcycle color.
     * @param engineSize The engine size in CC.
     * @param year The motorcycle year.
     * @param price The motorcycle price.
     */
    public Motorcycle(String make, String model, String color,
                      int engineSize, int year, double price) {

        this.make = make;
        this.model = model;
        this.color = color;
        this.engineSize = engineSize;
        this.year = year;
        this.price = price;
    }

    public String getMake() {
        return make;
    }

    public void setMake(String make) {
        this.make = make;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public int getEngineSize() {
        return engineSize;
    }

    public void setEngineSize(int engineSize) {
        this.engineSize = engineSize;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void start() {
        System.out.println("Motorcycle started!");
    }

    public void stop() {
        System.out.println("Motorcycle stopped.");
    }
}