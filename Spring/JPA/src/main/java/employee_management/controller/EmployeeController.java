package employee_management.controller;

import employee_management.entity.Employee;
import employee_management.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @PostMapping("/employees")
    public String addEmployee(@RequestBody Employee employee){
        employeeService.saveEmployee(employee);
        return "employee added.";
    }

    @GetMapping("/employees")
    public List<Employee> viewEmployee(){
        return employeeService.getEmployees();
    }

    @GetMapping("/employees/{firstname}")
    public Employee viewEmployee(@PathVariable("firstname") String name){
        return employeeService.findByFirstName(name);
    }


}
