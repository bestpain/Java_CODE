package challenges_designs_patterns.solid.lsp.q1.bad;

public class Penguin implements Bird{
    @Override
    public void fly() {
        throw new AssertionError("Unsupported operation Fly");
    }
}
