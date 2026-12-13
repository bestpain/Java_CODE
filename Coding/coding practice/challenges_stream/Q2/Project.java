package challenges_stream.Q2;

import java.util.List;

class Project {
    private String name;
    private int durationMonths;
    private List<Task> tasks;

    // constructors, getters

    public Project(String name, int durationMonths, List<Task> tasks) {
        this.name = name;
        this.durationMonths = durationMonths;
        this.tasks = tasks;
    }

    public String getName() {
        return name;
    }

    public int getDurationMonths() {
        return durationMonths;
    }

    public List<Task> getTasks() {
        return tasks;
    }

    @Override
    public String toString() {
        return "Project{" +
                "name='" + name + '\'' +
                ", durationMonths=" + durationMonths +
                ", tasks=" + tasks +
                '}';
    }
}
