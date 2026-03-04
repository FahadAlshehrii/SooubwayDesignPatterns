package Approach1;

public class VeggieWithFeta extends Veggie {
    public VeggieWithFeta() {
        description = "Veggie with Feta";
    }

    @Override
    public double getPrice() {
        return super.getPrice() + 0.75;
    }
}