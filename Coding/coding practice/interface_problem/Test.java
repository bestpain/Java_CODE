package interface_problem;

public class Test {
    public static void main(String[] args) {
        Transaction t1 = new CreditCardTransaction();
        Transaction t2 = new UPITransaction();

        t1.process(100.5);
        t2.process(50);
        t2.process(-90);

    }
}
