package Approach3;

public class ChipotleSauce extends CondimentDecorator {
    Sandwich sandwich;

    public ChipotleSauce(Sandwich sandwich) {
        this.sandwich = sandwich;
    }

    @Override
    public String getDescription() {
        return sandwich.getDescription() + ", Chipotle Sauce";
    }

    @Override
    public double getPrice() {
        return 0.75 + sandwich.getPrice();
    }
}