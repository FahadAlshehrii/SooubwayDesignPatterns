package Approach3;

public class Mayonnaise extends CondimentDecorator {
    Sandwich sandwich;

    public Mayonnaise(Sandwich sandwich) {
        this.sandwich = sandwich;
    }

    @Override
    public String getDescription() {
        return sandwich.getDescription() + ", Mayo";
    }

    @Override
    public double getPrice() {
        return 0.50 + sandwich.getPrice();
    }
}