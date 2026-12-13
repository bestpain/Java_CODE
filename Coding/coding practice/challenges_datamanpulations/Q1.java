package challenges_datamanpulations;

import java.util.List;

class User {
    private Long id;
    private String name;
    private String email;
    private boolean active;
    private String department;

    // constructor, getters

    public User(Long id, String name, String email, boolean active, String department) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.active = active;
        this.department = department;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public boolean isActive() {
        return active;
    }

    public String getDepartment() {
        return department;
    }
}

class UserSummary {
    private Long id;
    private String name;
    private String department;

    // constructor, getters

    public UserSummary(Long id, String name, String department) {
        this.id = id;
        this.name = name;
        this.department = department;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    @Override
    public String toString() {
        return "UserSummary{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", department='" + department + '\'' +
                '}';
    }
}

public class Q1 {
    public static void main(String[] args) {
        List<User> users = List.of(
                new User(1L, "John", "john@company.com", true, "Engineering"),
                new User(2L, "Alice", "alice@company.com", false, "HR"),
                new User(3L, "Bob", "bob@company.com", true, "Engineering"),
                new User(4L, "David", "david@company.com", true, "Finance"),
                new User(5L, "Emma", "emma@company.com", false, "Engineering")
        );
        System.out.println(getActiveUsers(users));
    }

    public static List<UserSummary> getActiveUsers(List<User> users) {
        return users.stream().filter(user -> user.isActive()).map(user -> new UserSummary(user.getId(), user.getName(), user.getDepartment())).toList();
    }
}
