package Approach3;


public abstract class Sandwich {
    String description = "Unknown Sandwich";
    double price;

    public String getDescription() {
        return description;
    }

    public abstract double getPrice();
}