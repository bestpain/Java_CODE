package polymorphism;

public class Test {
    public static void main(String[] args) {
        Payment upi = new UPIPayment();

        upi.pay(30);
    }
}
