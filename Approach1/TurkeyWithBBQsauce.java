package Approach1;

public class TurkeyWithBBQsauce extends Turkey {
    public TurkeyWithBBQsauce() {
        description = "Turkey with BBQ Sauce";
    }

    @Override
    public double getPrice() {
        return super.getPrice() + 0.65;
    }
}