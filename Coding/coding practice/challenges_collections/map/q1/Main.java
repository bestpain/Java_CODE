package challenges_collections.map.q1;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Student s1 = new Student(1, "Seth");
        Student s2 = new Student(2, "Brock");
        Student s3 = new Student(3, "Rock");
        Student s4 = new Student(1, "John");
        Student s5 = new Student(1, "seth");

        List<Student> studentList = Arrays.asList(s1,s2,s3,s4,s5);

        Map<Student, Integer> studentsMarksheetMath = new HashMap<>();
        Random random = new Random();
        for (Student s: studentList) {
            int marks = random.nextInt(50, 100);
            studentsMarksheetMath.put(s,marks);
        }

        Map<Student, Integer> studentsMarksheetScience = new HashMap<>();
        for (Student s: studentList) {
            int marks = random.nextInt(50, 100);
            studentsMarksheetScience.put(s,marks);
        }

        ClassRoom c1 = new ClassRoom("Math");
        ClassRoom c2 = new ClassRoom("Science");
        ClassRoom c3 = new ClassRoom("math");

        Map<ClassRoom, Map<Student, Integer>> classRoomStudentMap = new HashMap<>();
        classRoomStudentMap.put(c1, studentsMarksheetMath);
        classRoomStudentMap.put(c2, studentsMarksheetScience);
        classRoomStudentMap.put(c3, studentsMarksheetMath);

        ClassRoom.printAll(classRoomStudentMap);
    }
}
