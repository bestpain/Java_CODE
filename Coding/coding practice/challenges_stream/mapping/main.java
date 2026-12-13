package challenges_stream.mapping;


import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


public class main {
    public static void main(String[] args) {
        List<Employee> employees = new Employees().getEmployees();
        List<String> words = List.of(
                "computer",
                "umbrella",
                "unusual",
                "student",
                "cup",
                "vacuum",
                "hello"
        );

        List<String> names = employees.stream().map(i-> i.name()).toList();
        System.out.println(names);

        System.out.println(employees.stream().collect(Collectors.toMap(  e -> e.name(),
                emp -> emp.name().length())));

        Map<String, Long> wordCount = words.stream().map(word ->  Map.entry(word, word.chars().filter(ch -> ch == 'u').count()))
                .filter(e -> e.getValue() > 1)
                .collect(Collectors.toMap(e->e.getKey(), e->e.getValue()));

        System.out.println(wordCount);
    }
}
