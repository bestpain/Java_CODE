package interface_problem;

public class CreditCardTransaction implements Transaction{
    @Override
    public String getType() {
        return "Credit Card";
    }
}
