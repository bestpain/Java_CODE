import ChallengeOne.Bike;
import ChallengeOne.Car;
import ChallengeOne.Vehicle;
import ChallengeThree.*;
import ChallengeTwo.Developer;
import ChallengeTwo.Employee;
import ChallengeTwo.Manager;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Test {
    public static void main(String[] args) {
//        Vehicle v1 = new Car("maruti", 2010, 4);
//        Vehicle v2 = new Bike("hero", 2017, true);
//
//        v1.displayInfo();
//        v2.displayInfo();

        System.out.println("-----------------\n");


//        List<Employee> employeeList = new ArrayList<>(Arrays.asList(new Manager("john", 99000, 5),
//                new Manager("seth", 15999.5, 3),
//                new Manager("randy", 29999.4, 11)
//        ));
//
//        employeeList.add(new Developer("sachin",45000.78,"C++"));
//        employeeList.add(new Developer("rohit",65700.99,"Java"));
//
//        employeeList.forEach(System.out::println);


        System.out.println("-----------------\n");

        Item b1 = new Book("The effect",2014, new String[]{"Ramesh","Suresh"});
        Item b2 = new Book("Rule of law",1995, new String[]{"kappoor"});

        Item m1 = new Magazine("Fashion show",2011, "V:2.0");
        Item m2 = new Magazine("Mahabharat",1999, "V.1.0");

        Item d1 = new DVD("trump",2024,160.50);
        Item d2 = new DVD("modi",2015, 210.4);

        Library theBoston  = new Library("Boston","USA");
        theBoston.addItems(b1);
        theBoston.addItems(b2);
        theBoston.addItems(m1);
        theBoston.addItems(m2);
        theBoston.addItems(d1);
        theBoston.addItems(d2);

        System.out.println(theBoston);
        theBoston.viewItem().forEach(System.out::println);
    }

}
