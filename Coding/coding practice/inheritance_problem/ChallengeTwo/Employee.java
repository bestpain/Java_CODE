package ChallengeTwo;

public abstract class Employee {
    private final String name;
    private double salary;

    public Employee(String name, double salary){
        this.name = name;
        this.salary = salary;
    }

    abstract double calculateBonus();

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }

    @Override
    public String toString() {
        return "Employee name is %s and salary is %.2f with bonus of %.2f\n".formatted(getName(),getSalary(),calculateBonus());
    }
}
