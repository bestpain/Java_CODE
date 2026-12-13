package challenges_datamanpulations.phase1;

import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.stream.IntStream;

public class Main {
    public static void main(String[] args) {
        List<User> usersWithDuplicates = List.of(
                new User(1, "Alice", "Engineering", 80000, true),
                new User(2, "Bob", "HR", 60000, true),
                new User(1, "Alice Updated", "Engineering", 85000, true),
                new User(3, "Charlie", "Engineering", 95000, false),
                new User(2, "Bob Updated", "HR", 65000, true),
                new User(4, "David", "Sales", 70000, true)
        );

        System.out.println(usersWithDuplicates);
        System.out.println(toggleUserStatus(usersWithDuplicates, 3));
        System.out.println(removeUserById(usersWithDuplicates, 3));
        System.out.println(addUser(usersWithDuplicates, new User(99, "end user", "QA", 45676, true)));
        System.out.println(addUserAfterSelectedUser(usersWithDuplicates, 2, new User(4, "end user", "QA", 45676, true)));
        System.out.println(replaceAUser(usersWithDuplicates, 4, new User(44, "end user", "QA", 45676, true)));
        System.out.println(updateNameProperty(usersWithDuplicates, 3, "Beta"));
        System.out.println(updateSalaryForGivenDepartment(usersWithDuplicates, "Engineering", 20));
        System.out.println(getUniqueUsers(usersWithDuplicates));
        System.out.println(getUniqueUsersUsingStreams(usersWithDuplicates));


    }

    public static List<User> toggleUserStatus(List<User> users, int id) {
        List<User> updatedUsers = users.stream().map(user -> user.getId() == id ?
                new User(user.getId(), user.getName(), user.getDepartment(), user.getSalary(), !user.isActive()) : user).toList();
        return updatedUsers;
    }

    public static List<User> removeUserById(List<User> users, int id) {
        return users.stream().filter(user -> user.getId() != id).toList();
    }

    public static List<User> addUser(List<User> users, User newUser) {
        List<User> usersCopy = new ArrayList<>(users);
        usersCopy.add(newUser);
        return usersCopy;
    }

    public static List<User> addUserAfterSelectedUser(List<User> users, int userId, User newUser) {
//        int index = users.indexOf(newUser);
        int index = IntStream.range(0, users.size()).filter(i -> users.get(i).getId() == userId).findFirst().orElse(-1);
        if (index == -1)
            return users;
        List<User> result = new ArrayList<>(users);
        result.add(index + 1, newUser);

        return result;
    }

    public static List<User> replaceAUser(List<User> users, int userId, User newUser) {
        int index = IntStream.range(0, users.size()).filter(i -> users.get(i).getId() == userId).findFirst().orElse(-1);
        if (index == -1)
            return users;

        List<User> result = new ArrayList<>(users);
        result.set(index, newUser);

        return result;
    }

    public static List<User> updateNameProperty(List<User> users, int userId, String name) {
        return users.stream().map(user -> user.getId() == userId
                ? new User(user.getId(), name, user.getDepartment(), user.getSalary(), user.isActive())
                : user).toList();
    }

    public static List<User> updateSalaryForGivenDepartment(List<User> users, String department, int percent) {
        return users.stream().map(user -> user.getDepartment().equals(department) ?
                new User(user.getId(), user.getName(), user.getDepartment(), user.getSalary() * (1 + percent / 100.0), user.isActive())
                : user).toList();
    }

    public static List<User> getUniqueUsers(List<User> users) {
        return new ArrayList<>(new LinkedHashSet<>(users));
    }

    public static List<User> getUniqueUsersUsingStreams(List<User> users) {
        return users.stream().distinct().toList();
    }
}
