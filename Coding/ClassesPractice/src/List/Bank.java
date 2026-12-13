package List;

import java.util.ArrayList;

public class Bank {
    private ArrayList<Customer> customers;

    public Bank(){
        customers = new ArrayList<>();

    }

    public void addCustomer(Customer member){
        customers.add(member);
    }

    public void addTransaction(Customer member, double amount){
        if(customers.contains(member)){
            member.setTransactions(amount);
        }
    }

    public void printTransactions(Customer member){
        if(customers.contains(member)){
            System.out.println(member.getName()+" "+member.getTransactions());
        }
        System.out.println("sfd");
    }

}
