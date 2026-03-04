package Approach1;

public class TunaWithSriracha extends Tuna {
    public TunaWithSriracha() {
        description = "Tuna with Sriracha";
    }

    @Override
    public double getPrice() {
        return super.getPrice() + 0.50;
    }
}