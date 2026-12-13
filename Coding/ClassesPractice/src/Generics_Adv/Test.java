package Generics_Adv;

import Generics_Adv.util.QueryItem;
import Generics_Adv.util.QueryList;

import java.util.ArrayList;
import java.util.List;

record Employee(String name) implements QueryItem {
    @Override
    public boolean matchFieldValue(String fieldName, String value) {
        return false;
    }
};

public class Test {
    public static void main(String[] args) {
        int count = 10;
        List<Student> students = new ArrayList<Student>();

        for (int i = 0; i < count; i++) {
            students.add(new Student());
        }
        printMoreList(students);

        List<LPAStudent> lpaStudents = new ArrayList<>();

        for (int i = 0; i < count; i++) {
            lpaStudents.add(new LPAStudent());
        }
        printList(lpaStudents);
        printMoreList(lpaStudents);

        testList(new ArrayList<String>(List.of("Apple", "Banana", "Cherry")));
        testList(new ArrayList<Integer>(List.of(1, 2, 3)));

        QueryList<LPAStudent> queryList = new QueryList<>(lpaStudents);
        var matches = queryList.getMatches("course", "Java");
        printMoreList(matches);

        //calling static generic method
        List<LPAStudent> students2021 = QueryList.getMatches(lpaStudents, "YearStarted", "2021");
        printMoreList(students2021);

        //explicit type define for generic
        var pythonMatches = QueryList.<Student>getMatches(new ArrayList<>(), "course", "Python");
        printMoreList(pythonMatches);

        //upper bound in generics
//        QueryList<Employee> employeeList = new QueryList<>();
    }

//    public static <T> void printList(List<T> students) {
//        for (var student : students) {
//            System.out.println(student);
//        }
//        System.out.println();
//    }

    public static <T extends Student> void printList(List<T> students) {
        for (var student : students) {
            System.out.println(student.getYearStarted() + ": " + student);
        }
        System.out.println();
    }

    public static void printMoreList(List<? extends Student> students) {
        for (var student : students) {
            System.out.println(student.getYearStarted() + ": " + student);
        }
        System.out.println();
    }

//    public static void printMoreList(List<? super Student> students) {
//        for (var student : students) {
//            System.out.println(student);
//        }
//        System.out.println();
//    }

    public static void testList(List<?> students) {
        for (var element : students) {
            if (element instanceof String s) {
                System.out.println("String: " + s.toLowerCase());
            } else if (element instanceof Integer i) {
                System.out.println("Integer: " + i.floatValue());
            }
        }
    }
}
