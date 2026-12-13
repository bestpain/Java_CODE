package challenges_designs_patterns.solid.isp.q2.good;

public class Waiter implements WaiterTasks {
    @Override
    public void takeOrder() {
        System.out.println("Taking order...");
    }

    @Override
    public void serveFoodAndDrinks() {
        System.out.println("Serving food and drinks...");
    }
}
