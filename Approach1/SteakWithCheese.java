package Approach1;

public class SteakWithCheese extends Steak {
    public SteakWithCheese() {
        description = "Steak with Cheese";
    }

    @Override
    public double getPrice() {
        return super.getPrice() + 1.00;
    }
}