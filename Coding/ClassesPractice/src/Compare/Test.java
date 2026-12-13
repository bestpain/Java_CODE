package Compare;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Random;

public class Test {
    public static void main(String[] args) {
        //integer compare
        Integer five = 5;
        Integer[] others = {0, 5, 10, -50, 50};
        for (Integer i : others) {
            int val = five.compareTo(i);
            System.out.printf("%d is %s compared to %d %d\n", five, val == 0 ? "==" : val > 0 ? ">" : "<", i, val);
        }

        //string compare
        String banana = "banana";
        String[] fruits = {"apple", "banana", "pear", "Banana"};
        for (String s : fruits) {
            int val = banana.compareTo(s);
            System.out.printf("%s is %s compared to %s %d\n", banana, val == 0 ? "==" : val > 0 ? ">" : "<", s, val);
        }

        Arrays.sort(fruits);
        System.out.println(Arrays.toString(fruits));

        //Comparing class objects using comparable interace
        Student[] students = new Student[]{
                new Student("Raju"),
                new Student("Gopal"),
                new Student("Amit")
        };

        Arrays.sort(students);
        System.out.println(Arrays.toString(students));

//        System.out.printf("%d\n",(int) 'm');
//        System.out.printf("%d\n",(int) 's');
        System.out.println(new Student("Amit").compareTo(new Student("Rock")));

        //using comparator interface
        Comparator<Student> gpaSorter = new StudentGPAComparator();
        Arrays.sort(students,gpaSorter);
        System.out.println(Arrays.toString(students));
        //reversing
        Arrays.sort(students,gpaSorter.reversed());
        System.out.println(Arrays.toString(students));

    }
}

class StudentGPAComparator implements Comparator<Student> {

    @Override
    public int compare(Student o1, Student o2) {
        int gpaCompare = Double.compare(o1.gpa, o2.gpa);
        if (gpaCompare != 0) return gpaCompare;
        return o1.name.compareTo(o2.name);
    }
}

class Student implements Comparable<Student> {
    String name;
    private static int LAST_ID = 1000;
    private int id;
    protected double gpa;
    private static Random random = new Random();

    public Student(String name) {
        this.name = name;
        this.id = LAST_ID++;
        gpa = random.nextDouble(1.0, 20.0);
    }

    @Override
    public String toString() {
        return "%d - %s (%.2f)".formatted(id, name, gpa);
    }

//    @Override
//    public int compareTo(Student o) {

    /// /        Student other = (Student) o;
//        return name.compareTo(o.name);
//    }
    @Override
    public int compareTo(Student o) {
        return Integer.valueOf(id).compareTo(Integer.valueOf(o.id));
    }
}
