package Restaurant;

public class Burger extends Item {
    private Item extra1;
    private Item extra2;
    private Item extra3;

    public Burger(String name, double price) {
        super(name, "Burger", price);
    }


    @Override
    public double getAdjustedPrice() {
        return getBasePrice() + ((extra1 == null) ? 0 : extra1.getAdjustedPrice())
                + (extra2 == null ? 0 : extra2.getAdjustedPrice()) + (extra3 == null ? 0 : extra3.getAdjustedPrice());
    }

    public static double getExtraPrice(String topping){
        return switch (topping){
            case "Cheese", "Mushroom" -> 30;
            case "Panneer" -> 50;
            case "Onion","Tomato" -> 10;
            case "Chicken" -> 60;
            default -> 0.0;
        };
    }

    public void addToppings(String topping) {
        Item extra = new Item(topping,"TOPPING", getExtraPrice(topping));
        if (extra1 == null) extra1 = extra;
        else if (extra2 == null) extra2 = extra;
        else if (extra3 == null) extra3 = extra;
        else System.out.println("Maximum 3 toppings allowed");
    }

    public void printItemizedList(){
        printItem("BASE BURGER",getAdjustedPrice());
        if(extra1!= null){
            extra1.printItem();
        }
        if(extra2!= null){
            extra2.printItem();
        }
        if(extra3!= null){
            extra3.printItem();
        }
    }

    @Override
    public void printItem() {
        printItemizedList();
        System.out.println("-".repeat(30));
        super.printItem();
    }
}
