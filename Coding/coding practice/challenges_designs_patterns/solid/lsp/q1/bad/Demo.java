package challenges_designs_patterns.solid.lsp.q1.bad;

public class Demo {
    public static void main(String[] args) {
        Bird sparrow = new Sparrow();
        Bird penguin = new Penguin();

        sparrow.fly();
        penguin.fly();
    }
}
