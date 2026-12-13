package challenges_collections.stream;

import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.function.Consumer;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        Employee e1 = new Employee("John", "Hall of fame", 3434.34);
        Employee e2 = new Employee("Drew", "Former Champion", 2434.34);
        Employee e3 = new Employee("Punk", "Former Champion", 4434.34);
        Employee e4 = new Employee("Seth", "WWE Champion", 45340.55);
        Employee e5 = new Employee("Miz", "IC Champion", 2221.4);
        Employee e6 = new Employee("Chris", "IC Champion", 6627);
        Employee e7 = new Employee("Roman", "WWE Champion", 8976);

//        List<Employee> employeeList = List.of(e1, e2, e3, e4, e5, e6, e7);
//        System.out.println(getHighestPaidEmployee(employeeList));
//        System.out.println("------------");
//        sortBySalary(employeeList);
//        System.out.println("------------");
//        System.out.println(averageSalary(employeeList));

    }

//    public static Employee getHighestPaidEmployee(List<Employee> employees) {
//        return employees.stream().max(Comparator.comparing(Employee::getSalary)).get();
//    }
//
//    public static void sortBySalary(List<Employee> employees) {
//        employees.stream().sorted(Comparator.comparing(Employee::getSalary).reversed())
//                .forEach(System.out::println);
//    }

}
