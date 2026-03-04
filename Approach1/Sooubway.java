package Approach1;

public class Sooubway {
    public static void main(String[] args) {

        Sandwich chickenSandwich = new Chicken();
        System.out.println(
                chickenSandwich.getDescription() +
                        " $" + chickenSandwich.getPrice()
        );

        Sandwich ChickenWithKetchup = new ChickenWithKetchup();
        System.out.println(
                ChickenWithKetchup.getDescription() +
                        " $" + ChickenWithKetchup.getPrice()
        );
    }
}
