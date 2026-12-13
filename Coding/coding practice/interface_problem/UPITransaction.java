package interface_problem;

public class UPITransaction implements Transaction {
    @Override
    public String getType() {
        return "UPI";
    }
}
