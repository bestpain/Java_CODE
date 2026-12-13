package challenges_stream.mapping;

import java.util.List;

record Employee(int id,
                String name,
                String department,
                int salary,
                int age) {
};

public class Employees {
    public List<Employee> employees;
    public Employees(){
        employees = List.of(
                new Employee(101, "John",   "Engineering", 90000, 28),
                new Employee(102, "Alice",  "Engineering", 85000, 30),
                new Employee(103, "Bob",    "Engineering", 90000, 26),

                new Employee(104, "David",  "HR",          60000, 32),
                new Employee(105, "Emma",   "HR",          75000, 29),
                new Employee(106, "Chris",  "HR",          60000, 27),

                new Employee(107, "Frank",  "Sales",       70000, 31),
                new Employee(108, "Grace",  "Sales",       82000, 25),
                new Employee(109, "Henry",  "Sales",       82000, 29),
                new Employee(110, "Ivy",    "Sales",       95000, 35),

                new Employee(111, "Jack",   "Finance",     88000, 40),
                new Employee(112, "Kate",   "Finance",     78000, 27),
                new Employee(113, "Leo",    "Finance",     88000, 30),

                new Employee(114, "Mia",    "Support",     50000, 24),
                new Employee(115, "Noah",   "Support",     55000, 26),
                new Employee(116, "Olivia", "Support",     65000, 28)
        );
    }

    public List<Employee> getEmployees(){
        return employees;
    }
}
