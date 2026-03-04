package Approach3;

public class BlueCheese extends CondimentDecorator {
    Sandwich sandwich;

    public BlueCheese(Sandwich sandwich) {
        this.sandwich = sandwich;
    }

    @Override
    public String getDescription() {
        return sandwich.getDescription() + ", Blue Cheese";
    }

    @Override
    public double getPrice() {
        return 1.00 + sandwich.getPrice();
    }
}