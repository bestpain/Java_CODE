package challenges_stream.employee;

import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
                new Employee(1, "John", "HR", 40000),
                new Employee(2, "Alice", "IT", 60000),
                new Employee(3, "Bob", "Finance", 55000),
                new Employee(4, "David", "IT", 75000),
                new Employee(5, "Carol", "HR", 50000)
        );

        // 1. Highest paid employee
        employees.stream().max((e1, e2) -> (int) e1.getSalary() - (int) e2.getSalary())
                .ifPresent(e -> System.out.println("Highest paid employee is " + e.getName() + " with salary of " + e.getSalary()));

        employees.stream().max(Comparator.comparingDouble(Employee::getSalary))
                .ifPresent(e -> System.out.println(e.getSalary()));

        // 2. employees sorted by salary (descending)
        List<Employee> sortedBySalary = employees.stream().sorted((e1, e2) -> (int) (e2.getSalary() - e1.getSalary()))
                .collect(Collectors.toCollection(ArrayList::new));

        sortedBySalary.forEach(i -> System.out.println(i));

        // 2. IT employees sorted by salary (descending)
        List<Employee> itEmployees = employees.stream()
                .filter(e -> e.getDepartment().equalsIgnoreCase("IT"))
                .sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
                .collect(Collectors.toList());
        System.out.println("IT Department: " + itEmployees);

        // 3. Average salary
        double avgSalary = employees.stream()
                .mapToDouble(Employee::getSalary)
                .average()
                .orElse(0.0);
        System.out.println("Average Salary: " + avgSalary);

        // 4. Department -> employee count
        // 4. Department -> employee count
        Map<String, Long> deptCount = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.counting()));
        System.out.println("Department Counts: " + deptCount);

        // 5. Uppercase names sorted alphabetically
        List<String> upperNames = employees.stream()
                .map(e -> e.getName().toUpperCase())
                .sorted()
                .collect(Collectors.toList());
        System.out.println("Uppercase Names: " + upperNames);
    }
}
