package polymorphism;

public class UPIPayment implements Payment{
    @Override
    public void pay(double amount) {
        System.out.printf("Paid %.2f using UPI",amount);
    }
}