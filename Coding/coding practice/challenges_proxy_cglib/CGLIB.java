package challenges_proxy_cglib;

class PaymentServiceO {
    public void pay() {
        System.out.println("Real payment executed");
    }
}

// Conceptual generated subclass — not code you write yourself.
class PaymentService$$Proxy extends PaymentServiceO {
    @Override
    public void pay() {
        System.out.println("Before method");
        super.pay();
        System.out.println("After method");
    }
}

public class CGLIB {
    public static void main(String[] args) {
        PaymentServiceO paymentService = new PaymentService$$Proxy();
        paymentService.pay();
    }
}
