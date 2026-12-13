package challenges_stream.Q2;

import java.util.List;

class Employee {
    private int id;
    private String name;
    private String department;
    private List<Project> projects;

    // constructors, getters

    public Employee(int id, String name, String department, List<Project> projects) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.projects = projects;
    }

    public String getDepartment() {
        return department;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<Project> getProjects() {
        return projects;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", department='" + department + '\'' +
                '}';
    }
}

