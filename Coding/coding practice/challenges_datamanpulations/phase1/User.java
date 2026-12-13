package challenges_datamanpulations.phase1;

public class User {
    private final int id;
    private final String name;
    private final String department;
    private final double salary;
    private final boolean active;

    public User(int id, String name, String department, double salary, boolean active) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
        this.active = active;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public double getSalary() {
        return salary;
    }

    public boolean isActive() {
        return active;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", department='" + department + '\'' +
                ", salary=" + salary +
                ", active=" + active + '\n' +
                '}';
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof User other)) return false;

        other = (User) obj;
        return other.getId() == this.getId();
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }
}
