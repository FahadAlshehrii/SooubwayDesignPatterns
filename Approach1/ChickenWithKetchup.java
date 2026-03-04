package Approach1;

public class ChickenWithKetchup extends Chicken {
    public ChickenWithKetchup() {
        description = "Chicken with Ketchup";
    }

    @Override
    public double getPrice() {
        return super.getPrice() + 0.50;
    }
}