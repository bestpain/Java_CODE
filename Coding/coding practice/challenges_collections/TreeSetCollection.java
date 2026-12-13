package challenges_collections;

import challenges_collections.map.MapSorting;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.TreeSet;

public class TreeSetCollection {
    record Student(int id, String name, double marks) {};

    public static void main(String[] args) {

        List<Student> students = List.of(
                new Student(1,"john",46.88),
                new Student(2,"punk", 89.08),
                new Student(3,"jinder",44),
                new Student(4, "brock", 89.09)
        );

        Comparator<Student> sortOnMarks = Comparator.comparingDouble((Student s) -> s.marks()).reversed();
        Comparator<Student> sortOnName = Comparator.comparing(s->s.name());

        TreeSet<Student> sortedStudentsBasedOnMarks = new TreeSet<>(sortOnMarks);

        for(Student student  : students) {
            sortedStudentsBasedOnMarks.add(student);
        }

        System.out.println(sortedStudentsBasedOnMarks);

    }
    
}
