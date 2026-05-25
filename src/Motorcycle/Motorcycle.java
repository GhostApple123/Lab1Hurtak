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
    private String make;

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getMake() {
        return make;
    }

    public void setMake(String make) {
        this.make = make;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public int getEngineSize() {
        return engineSize;
    }

    public void setEngineSize(int engineSize) {
        this.engineSize = engineSize;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    private String model;
    private int year;
    private int engineSize;
    private String color;
    private double price;

    public Motorcycle(String make, String model, int year,
                      int engineSize, String color, double price) {

        this.make = make;
        this.model = model;
        this.year = year;
        this.engineSize = engineSize;
        this.color = color;
        this.price = price;
    }
}