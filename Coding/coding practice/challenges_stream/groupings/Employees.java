package challenges_stream.groupings;

import java.util.List;

record Employee(
        int id,
        String name,
        String department,
        String city,
        int age,
        int salary
) {};

public class Employees {
    public List<Employee> employees;
    public Employees(){
        employees = List.of(
                new Employee(1, "Alice", "Engineering", "Bangalore", 28, 90000),
                new Employee(2, "Bob", "Engineering", "Bangalore", 35, 120000),
                new Employee(3, "Charlie", "Engineering", "Hyderabad", 31, 110000),
                new Employee(4, "David", "HR", "Bangalore", 30, 70000),
                new Employee(5, "Eva", "HR", "Hyderabad", 29, 75000),
                new Employee(6, "Frank", "Finance", "Mumbai", 40, 95000),
                new Employee(7, "Grace", "Finance", "Mumbai", 27, 85000),
                new Employee(8, "Helen", "Engineering", "Mumbai", 26, 95000),
                new Employee(9, "Ian", "HR", "Bangalore", 38, 82000),
                new Employee(10, "Jack", "Finance", "Hyderabad", 33, 99000)
        );
    }

    public List<Employee> getEmployees(){
        return employees;
    }
}
