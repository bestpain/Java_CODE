package streams.problem1;


import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

//Suppose you have a list of students with name and marks.
//        Goal:
//Filter students with marks > 50.
//Convert names to uppercase.
//Sort them alphabetically.
//Collect into a new list.

record Student(String name, int marks) {
}

public class Test {
    public static void main(String[] args) {
        List<Student> students = Arrays.asList(
                new Student("Alice", 40),
                new Student("Bob", 60),
                new Student("Charlie", 70),
                new Student("David", 30)
        );
        Comparator<Student> byName = (s1, s2) -> s1.name().compareTo(s2.name());

        List<String> above50MarksStudents = students.stream().filter(student -> student.marks() > 50)
                .map(student -> student.name().toUpperCase()).sorted().toList();

        System.out.println(above50MarksStudents);

    }
}
