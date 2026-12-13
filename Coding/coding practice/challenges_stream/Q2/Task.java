package challenges_stream.Q2;

class Task {
    private String title;
    private Status status;
    private int hoursSpent;

    // constructors, getters

    public Task(String title, Status status, int hoursSpent) {
        this.title = title;
        this.status = status;
        this.hoursSpent = hoursSpent;
    }

    public String getTitle() {
        return title;
    }

    public Status getStatus() {
        return status;
    }

    public int getHoursSpent() {
        return hoursSpent;
    }

    @Override
    public String toString() {
        return "Task{" +
                "title='" + title + '\'' +
                ", status=" + status +
                ", hoursSpent=" + hoursSpent +
                '}';
    }
}
