package Concurrrency.Six;

public class BankAccount {

    private double balance;
    private String name;

    private final Object nameLock = new Object();
    private final Object balanceLock = new Object();

    public BankAccount(String name, double balance) {
        this.balance = balance;
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        synchronized (nameLock) {
            this.name = name;
            System.out.println("Updated name : " + this.name);
        }
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {

        try {
            System.out.println("Deposit - Talking to the teller at the bank...");
            Thread.sleep(7000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        synchronized (balanceLock) {
            double origBalance = balance;
            balance += amount;
            System.out.printf("STARTING BALANCE: %.0f, DEPOSIT (%.0f)" +
                    " : NEW BALANCE = %.0f%n", origBalance, amount, balance);
            addPromotionalOffer(amount);
        }
    }

    public synchronized void withdraw(double amount) {

        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        double origBalance = balance;
        if (amount <= balance) {
            balance -= amount;
            System.out.printf("STARTING BALANCE: %.0f, WITHDRAWAL (%.0f)" +
                    " : NEW BALANCE = %.0f%n", origBalance, amount, balance);
        } else {
            System.out.printf("STARTING BALANCE: %.0f, WITHDRAWAL (%.0f)" +
                    ": INSUFFICIENT FUNDS!", origBalance, amount);
        }
    }

    private void addPromotionalOffer(Double amount){
        if(amount > 5000){
            synchronized (balanceLock){
                this.balance+= 25;
                System.out.println("Congrats you won 25 dollar extra.");
            }
        }
    }
}

