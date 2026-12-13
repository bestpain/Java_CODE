import Banking.Account;
import Banking.Customer;
import Composition.SmartKitchen;
import People.Employee;
import People.HourlyEmployee;
import People.SalariedEmployee;
import Polymorphism.Car;
import Polymorphism.ElectricCar;
import Polymorphism.GasPoweredCar;
import Restaurant.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class MainBackup extends Object {
    public static void main(String[] args) {

//        Account ac1 = new Account();
//        System.out.println("Account Balance::"+ac1.getAccountBalance());
//        ac1.addFunds(55.90);
//        System.out.println("Account Balance after adding funds :: "+ac1.getAccountBalance());
//        ac1.withdrawFunds(55.90);
//        System.out.println("Account Balance after withdrwaing funds :: "+ac1.getAccountBalance());

//        Customer c1 = new Customer("Raju",200000.55,"raju@gmail.com");
//        System.out.println("Customer Details :: " + c1.getName() + " " + c1.getCreditLimit() + " " + c1.getEmail());
//        Customer c2 = new Customer();
//        System.out.println("Customer Details :: " + c2.getName() + " " + c2.getCreditLimit() + " " + c2.getEmail());

//        Employee e11 = new Employee(); // always calls the parent constructor

        //Inheritance
//        Employee e1 = new Employee("shub","1980-05-02","2020-04-10");
//        System.out.println(e1);
//        Employee e2 = new Employee("don","1990-05-02","2022-04-10");
//        System.out.println(e2);
//
//        SalariedEmployee se1 = new SalariedEmployee("Rohit","2001-06-25", 100000.00,"12-02-24");
//        System.out.println("Age of Employee :: "+se1.getAge());
//        se1.retire();
//        System.out.println("Pension of employee is "+ se1.collectPay());
//
//        SalariedEmployee se2 = new SalariedEmployee("ROB","2001-06-25", 80000.00,"12-02-24");
//        System.out.println("Salary of employee is "+ se2.collectPay());
//        System.out.println(se2);
//
//
//        HourlyEmployee eh2 = new HourlyEmployee("cena","2001-06-25", 10,"12-02-24");
//        System.out.println("Day payout of employee is "+ eh2.collectPay());
//        System.out.println("Double payout of employee is "+ eh2.getDoublePay());
//        System.out.println(eh2);

        //Composition
//        SmartKitchen sk1 = new SmartKitchen();
//        sk1.addWater();
//        sk1.getBrewMaster().brewCoffee();
//        sk1.getDishWasher().doDishes();
//        sk1.getIceBox().orderFood();
//        sk1.doKitchenWork(sk1.getIceBox());
//        sk1.getIceBox().orderFood();
//
//        //make every machine stop
//        sk1.setKitchenState(false,false,false);
//        sk1.getBrewMaster().brewCoffee();
//        sk1.getDishWasher().doDishes();
//        sk1.getIceBox().orderFood();

//        // Polymorphism
//        Car c1 = new GasPoweredCar("gas1",10,2);
//        // type casting
//        GasPoweredCar g1 = (GasPoweredCar) c1;
//        g1.drive();
//
//        // objects creation using class static
//        Car gas1 = Car.generateCarType("gas","maruti wagonr");
//        gas1.startEngine();
//
//        // type casting ex 2
//        Car c2 = new ElectricCar("electric tata",20,6);
//        c2.drive();
//        if(c2.getClass().getSimpleName().equals("ElectricCar")){
//            ElectricCar e1 = (ElectricCar) c2;
//            e1.charge();
//        }
//
//        // instance of
//        Car c3 = new ElectricCar("Ola EV",40,6);
//        c3.drive();
//        if(c3 instanceof  ElectricCar){
//            ElectricCar e2 = (ElectricCar) c3;
//            e2.charge();
//        }

        // Restaruant Order
//        Item i1 = new Item("Veg cheesy","Burger",80);
//        i1.printItem();
//        i1.setSize("LARGE");
//        i1.printItem();

//        Burger b1= new Burger("Chicken Burger",200);
//        b1.addToppings("Chicken");
//        b1.printItem();

    }
}