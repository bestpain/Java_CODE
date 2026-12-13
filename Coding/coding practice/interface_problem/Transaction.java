package interface_problem;

public interface Transaction {
    String getType();

    default void process(double amount){
        if(checkAmount(amount)) printSummary(getType(),amount);
        else System.out.println("Invalid amount");
    }

    static boolean checkAmount(double amount) {
        return amount>0;
    }

    default void printSummary(String type, double amount) {
        printLog(type, amount);
    }

    private void printLog(String type, double amount) {
        System.out.printf("%s transaction done for amount: %.2f\n", type, amount);
    }
}
