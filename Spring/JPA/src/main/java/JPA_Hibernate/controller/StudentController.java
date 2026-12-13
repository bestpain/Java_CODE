package JPA_Hibernate.controller;

import JPA_Hibernate.entity.Student;
import JPA_Hibernate.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@RestController
public class StudentController {
    private StudentService studentService;

    @Autowired
    public StudentController(StudentService theStudentService) {
        studentService = theStudentService;
    }

    @PostMapping("/student")
    public String createStudent(@RequestBody Student student) {
        studentService.addStudent(student);
        return "Student saved successfully.";
    }

    @GetMapping(value = "/getstudent", params = "id")
    public String getStudent(@RequestParam int id) {
        Student student = studentService.getStudentById(id);
        if (student != null) return student.getFirstName();
        else return "Not found";
    }

    @GetMapping(value = "/getstudent", params = "firstname")
    public String getStudent(@RequestParam("firstname") String firstName) {
        if (!firstName.matches("[a-zA-Z]+")) { // allow only letters
            return "Invalid name format";
        }
        List<Student> student = studentService.getStudentByFirstName(firstName);
        if (student != null) {
            String[] emails = new String[student.size()];
            for (int i = 0; i < student.size(); i++) {
                emails[i] = student.get(i).getEmail();
            }
            return Arrays.toString(emails);
        }
        return "No results";
    }

    @GetMapping(value = "/getstudent")
    public List<Student> getAllStudent() {
        List<Student> student = studentService.getAllStudents();
        return student;
    }

    @PutMapping(value="/student/{firstname}",params = "newname")
    public int updateFirstNameForStudent(@PathVariable("firstname") String firstName, @RequestParam("newname") String newFirstName){
        return studentService.updateStudentByName(newFirstName,firstName);
    }

    @DeleteMapping("/student/remove/{id}")
    public void deleteStudentById(@PathVariable int id){
        studentService.deleteStudentById(id);
    }
}