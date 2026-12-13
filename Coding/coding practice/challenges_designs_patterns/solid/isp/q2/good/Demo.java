package challenges_designs_patterns.solid.isp.q2.good;

public class Demo {
    public static void main(String[] args) {
        Waiter waiter = new Waiter();
        Chef chef = new Chef();

        waiter.takeOrder();
        waiter.serveFoodAndDrinks();

        chef.prepareFood();
        chef.decideMenu();
    }
}
