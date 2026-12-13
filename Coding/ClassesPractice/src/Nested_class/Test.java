package Nested_class;

import Nested_class.Domain.Employee;
import Nested_class.Domain.EmployeeComparator;
import Nested_class.Domain.StoreEmployee;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Test {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>(List.of(
                new Employee(123, "Rock", 1990),
                new Employee(223, "Cena", 2000),
                new Employee(323, "Seth", 2010),
                new Employee(423, "Jinder", 2015),
                new Employee(523, "Aj styles", 2020)
        ));

//        Comparator<Employee> empComp = new EmployeeComparator<Employee>();
//        employees.sort(empComp);

        //using nested class
        employees.sort(new Employee.EmployeeComparator<>("Yearstarted").reversed());
        for (Employee employee : employees) {
            System.out.println(employee);
        }

        List<StoreEmployee> storeEmps = new ArrayList<>(List.of(new StoreEmployee(454, "Mark", 1999, "FLIPKART"),
                new StoreEmployee(455, "Scott", 1999, "BLINKIT"),
                new StoreEmployee(456, "Chris", 1996, "FLIPKART"),
                new StoreEmployee(457, "Dave", 1995, "AMAZON"),
                new StoreEmployee(458, "Rob", 1993, "AMAZON")));

        StoreEmployee genericEmployee = new StoreEmployee();
        StoreEmployee.StoreComparator storeComparator = genericEmployee.new StoreComparator();
        storeEmps.sort(storeComparator);

        for(StoreEmployee emp: storeEmps){
            System.out.println(emp);
        }

        addPigLatinName(storeEmps);
    }

    public static void addPigLatinName(List<? extends StoreEmployee> list){

        String lastName = "Piggy";

        class DecoratedEmployee implements Comparable<DecoratedEmployee>{
            private String pigLatinName;
            private Employee originalInstance;


            public DecoratedEmployee(Employee originalInstance, String pigLatinName) {
                this.originalInstance = originalInstance;
                this.pigLatinName = pigLatinName + " " + lastName;
            }

            @Override
            public String toString() {
                return originalInstance.toString() + " " + pigLatinName;
            }

            @Override
            public int compareTo(DecoratedEmployee o) {
                return pigLatinName.compareTo(o.pigLatinName);
            }
        }

        List<DecoratedEmployee> newList = new ArrayList<>(list.size());
        for(var emp: list){
            String name = emp.getName();
            String pigLatin = name.substring(1)+ name.charAt(0) + "ay";
            newList.add(new DecoratedEmployee(emp,pigLatin));
        }

        newList.sort(null);

        for(var dEmployee: newList){
            System.out.println(dEmployee.originalInstance.getName() + " " + dEmployee.pigLatinName);
        }
    }
}
