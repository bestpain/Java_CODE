package JPA_Hibernate.service;

import JPA_Hibernate.entity.Student;
import JPA_Hibernate.repository.StudentDAO;
import JPA_Hibernate.repository.StudentRepository;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    private final StudentRepository studentRepository;

    @Autowired
    public StudentService(StudentRepository theStudentRepository) {
        studentRepository = theStudentRepository;
    }

    @Transactional
    public void addStudent(Student student) {
        if (student.getFirstName() == null || student.getFirstName().isEmpty())
            throw new IllegalArgumentException("first name cant be empty.");

        studentRepository.save(student);
    }

    public Student getStudentById(Integer id) {
        return studentRepository.findById(id);
    }

    public List<Student> getStudentByFirstName(String name) {
        System.out.println(name);
        return studentRepository.findByName(name);
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public int updateStudentByName(String name, String oldName) {
        return studentRepository.updateStudent(name, oldName);
    }

    public void deleteStudentById(int id){
        studentRepository.deleteStudent(id);
    }
}
