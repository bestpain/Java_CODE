package challenges_designs_patterns.solid.isp.q2.bad;

public class Demo {
    public static void main(String[] args) {
        RestaurantEmployee waiter = new Waiter();

        waiter.takeOrder();
        waiter.serveFoodAndDrinks();

        // These will throw exceptions
        waiter.prepareFood();
        waiter.cleanTheKitchen();
        waiter.decideMenu();
    }
}
