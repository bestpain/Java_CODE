package challenges_collections.map;

import challenges_collections.map.q1.Student;

import java.util.*;
import java.util.stream.Collectors;

public class MapSorting {
    record Student(int id, String name, double marks) {};

    public static void main(String[] args) {
        HashMap<Integer, Student> studentsMap = new HashMap<>();

        studentsMap.put(43,new Student(43,"rock", 34.08));
        studentsMap.put(1,new Student(1,"john",46.88));
        studentsMap.put(30,new Student(30,"jinder",44));
        studentsMap.put(2,new Student(2,"punk", 89.08));
        studentsMap.put(67,new Student(67,"rock", 34.08));
        studentsMap.put(32,new Student(32,"john",46.88));
        studentsMap.put(12,new Student(12,"jinder",44));
        studentsMap.put(29,new Student(29,"punk", 89.08));

        System.out.println(studentsMap);
        //sorting using streams based on marks
        Map<Integer, Student> sortedMapByMark = studentsMap.entrySet().stream()
                .sorted(Comparator.comparingDouble((Map.Entry<Integer, Student> entry) -> entry.getValue().marks()))
                .collect(Collectors.toMap(
                        entry -> entry.getKey(),
                        entry -> entry.getValue(),
                        (a, b) -> a,
                        () -> new LinkedHashMap<>()
                ));

        System.out.println(sortedMapByMark);

        //collectin sorted result in list
        List<Map.Entry<Integer,Student>> sortedStudents = studentsMap.entrySet().stream()
                .sorted(Comparator.comparingDouble((Map.Entry<Integer, Student> entry) -> entry.getValue().marks()))
                .collect(Collectors.toList());
    }
}
