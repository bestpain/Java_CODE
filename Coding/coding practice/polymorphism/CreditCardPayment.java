package polymorphism;

public class CreditCardPayment implements Payment{
    @Override
    public void pay(double amount) {
        System.out.printf("Paid %.2f using Credit Card",amount);
    }
}
