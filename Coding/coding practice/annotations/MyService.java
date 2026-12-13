package annotations;

@Author(name = "nr", date = "2025-09-06")
public class MyService {

    private String name;

    public MyService(String name) {
        this.name = name;
    }

    @LogExecutionTime
    public void process() throws InterruptedException {
        // simulate work
        Thread.sleep(500);
        System.out.println("Processing "+ name);
    }

    public void anotherMethod() {
        System.out.println("Another method without annotation");
    }
}
