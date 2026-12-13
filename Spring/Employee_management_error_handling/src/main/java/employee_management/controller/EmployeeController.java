package employee_management.controller;

import employee_management.EmployeeNotFoundException;
import employee_management.dto.EmployeeErrorResponse;
import employee_management.entity.Employee;
import employee_management.service.EmployeeService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @ExceptionHandler
    public ResponseEntity<EmployeeErrorResponse> exceptionHandler(EmployeeNotFoundException exp){
        EmployeeErrorResponse employeeErrorResponse = new EmployeeErrorResponse();
        employeeErrorResponse.setStatus(HttpStatus.NOT_FOUND.value());
        employeeErrorResponse.setMessage(exp.getMessage());
        employeeErrorResponse.setTimestamp(System.currentTimeMillis());
        return new ResponseEntity<>(employeeErrorResponse,HttpStatus.NOT_FOUND);
    }

    @PostMapping("/employees")
    public String addEmployee(@RequestBody Employee employee){
        employeeService.saveEmployee(employee);
        return "employee added.";
    }

    @GetMapping("/employees")
    public List<Employee> viewEmployee(){
        return employeeService.getEmployees();
    }

    @GetMapping("/employees/{id}")
    public Employee getEmployeeById(@PathVariable int id) {
        return employeeService.findById(id);
    }

    @GetMapping("/employees/search")
    public Employee getEmployeeByFirstName(@RequestParam String firstname) {
        return employeeService.findByFirstName(firstname);
    }

}
