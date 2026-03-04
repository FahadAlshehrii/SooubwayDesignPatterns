package Approach1;

public class ChickenWithMayo extends Chicken {
    public ChickenWithMayo() {
        description = "Chicken with Mayo";
    }

    @Override
    public double getPrice() {
        return super.getPrice() + 0.30;
    }
}