package Restaurant;

import java.util.ArrayList;
import java.util.List;

public class Order {
    private int orderId;
    private double totalPrice;
    private Burger burger;
    private Item drink;
    private Item side;

    private static int orderNumber = 1;

    public Order(){
        this("regular","coca","fries");
    }
    public Order(String burgerType, String drink, String sides){
        burger = new Burger("Veg Basic",70);
//        drink = new Drink();
    }

}
