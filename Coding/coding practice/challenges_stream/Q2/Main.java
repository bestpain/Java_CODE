package challenges_stream.Q2;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Employee> employeeList = EmployeeList.employees;

        // 1. Find the department whose employees have spent the maximum total completed hours.
//        Map<String, List<Task>> projects =  employeeList.stream().collect(Collectors.groupingBy((e) -> e.getDepartment(), Collectors.collectingAndThen(
//                Collectors.toList(),
//                employees -> employees.stream().flatMap(employee -> employee.getProjects().stream())
//                                .flatMap(project -> project.getTasks().stream())
//                        .filter(task -> task.getStatus().equals(Status.COMPLETED)).collect(Collectors.summingInt(Task t -> t.g))())));

//        System.out.println(projects);
    }
}
