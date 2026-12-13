package Nested_class;

import Nested_class.Domain.Employee;
import Nested_class.Domain.EmployeeComparator;
import Nested_class.Domain.StoreEmployee;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class RunMethods {
    public static void main(String[] args) {
        List<StoreEmployee> storeEmps = new ArrayList<>(List.of(new StoreEmployee(454, "Mark", 1999, "FLIPKART"),
                new StoreEmployee(455, "Scott", 1999, "BLINKIT"),
                new StoreEmployee(456, "Chris", 1996, "FLIPKART"),
                new StoreEmployee(457, "Dave", 1995, "AMAZON"),
                new StoreEmployee(458, "Rob", 1993, "AMAZON")));

        var c0 = new EmployeeComparator<>(); //simple class
        var c1 = new Employee.EmployeeComparator<>(); // static nested class
        var c2 = new StoreEmployee().new StoreComparator<>(); // inner class

        //local class
        class NameSort<T> implements Comparator<StoreEmployee> {

            @Override
            public int compare(StoreEmployee o1, StoreEmployee o2) {
                return o1.getName().compareTo(o2.getName());
            }
        }

        var c3 = new NameSort<StoreEmployee>(); //local class

        //using anonymous class
        var c4 = new Comparator<StoreEmployee>() {
            @Override
            public int compare(StoreEmployee o1, StoreEmployee o2) {
                return o1.getName().compareTo(o2.getName());
            }
        };

        sortIt(storeEmps, c0);
        sortIt(storeEmps, c1);
        sortIt(storeEmps, c2);
        sortIt(storeEmps, c3);
        sortIt(storeEmps, c4);
        sortIt(storeEmps, new Comparator<StoreEmployee>() {
            @Override
            public int compare(StoreEmployee o1, StoreEmployee o2) {
                return o1.getName().compareTo(o2.getName());
            }
        });
    }

    public static <T> void sortIt(List<T> list, Comparator<? super T> comparator) {
        System.out.println("Sorting with Comparator: " + comparator.toString());
        list.sort(comparator);
        for (var employee : list) {
            System.out.println(employee);
        }
    }
}
