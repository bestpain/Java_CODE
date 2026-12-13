package JPA_Hibernate.repository;

import JPA_Hibernate.entity.Student;

import java.util.List;

public interface StudentDAO {
    void save(Student student);
    Student findById(Integer id);
    List<Student> findByName(String name);
    List<Student> findAll();
    int updateStudent(String name,String oldName);
    void deleteStudent(int id);
}
