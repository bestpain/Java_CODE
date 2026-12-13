package challenges_stream.groupings;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        String[] b = new String[]{"jinder","cena","punk","brock","randy"};
        Arrays.sort(b);

        List<Employee> employees = new Employees().getEmployees();
        System.out.println("Grouping employees by department");
        System.out.println(employees.stream().collect(Collectors.groupingBy(e->e.department())));
        System.out.println("Count employees by department");
        Map<String, Long> departmentCount = employees.stream().collect(Collectors.groupingBy(e->e.department(), Collectors.counting()));
        System.out.println(departmentCount);
        System.out.println("print employees for each department");
        System.out.println(employees.stream().collect(Collectors.groupingBy(e->e.department() , Collectors.mapping(e->e.name() , Collectors.toList()))));
        System.out.println("total salary per department");
        System.out.println(employees.stream().collect(Collectors.groupingBy(e->e.department() , Collectors.summingInt(e->e.salary()))));
        System.out.println("Average salary per department");
        System.out.println(employees.stream().collect(Collectors.groupingBy(e->e.department(), Collectors.averagingInt(e->e.salary()))));

        System.out.println("Highest salary per department");
        System.out.println(employees.stream().collect(Collectors.groupingBy(e->e.department(), Collectors.maxBy(Comparator.comparingInt(e->e.salary() )))));


        System.out.println(employees.stream().collect(Collectors.groupingBy(e->e.department(),
                        Collectors.collectingAndThen(Collectors.maxBy(Comparator.comparingInt(e->e.salary()) ),
                                opt -> opt.map(Employee::name).orElse(null)))));

        Map<String, List<String>> output = employees.stream().collect(Collectors.groupingBy(e->e.department(), Collectors.mapping(e->e.name() , Collectors.toList())));
        System.out.println(output);

        Map<String, String> highestEarningEmpl =employees.stream().collect(Collectors.groupingBy(e->e.department() ,
                Collectors.collectingAndThen(Collectors.maxBy(Comparator.comparingInt(e->e.salary())) ,
                        op -> op.map(e->e.name()).get())));

        Map<String, Map<String, String>> result = employees.stream().collect(Collectors.groupingBy(e->e.department(),
                Collectors.groupingBy(e->e.city(), Collectors.collectingAndThen(Collectors.maxBy(Comparator.comparingInt(e->e.salary())),
                        opt -> opt.map(e->e.name()).get()))));
        System.out.println(highestEarningEmpl);

        System.out.println(employees.stream().collect(Collectors.summingInt(e->e.salary())));

        List<List<Integer>> nested = List.of(List.of(1,2), List.of(3,4) ,List.of(5,6));
        System.out.println(nested.stream().flatMap(i->i.stream()).toList());
    }
}


