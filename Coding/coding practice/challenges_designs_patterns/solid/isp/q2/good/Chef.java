package challenges_designs_patterns.solid.isp.q2.good;

public class Chef implements ChefTasks{
    @Override
    public void prepareFood() {
        System.out.println("Preparing food...");
    }

    @Override
    public void decideMenu() {
        System.out.println("Deciding menu...");
    }
}
