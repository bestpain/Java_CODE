package JPA_Hibernate.repository;

import JPA_Hibernate.entity.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class StudentRepository implements StudentDAO {

    private EntityManager entityManager;

    @Autowired
    public StudentRepository(EntityManager theEntityManager) {
        entityManager = theEntityManager;
    }

    @Override
    public void save(Student student) {
        System.out.println("inside DAO " + student.getFirstName());
        entityManager.persist(student);
    }

    @Override
    public Student findById(Integer id) {
        System.out.println("inside DAO");
        Student student = entityManager.find(Student.class, id);
        return student;
    }

    @Override
    public List<Student> findByName(String name) {
        System.out.println("inside DAO findByName");
        TypedQuery<Student> findByNameQuery = entityManager.createQuery("From Student where firstName=:theData", Student.class);
        findByNameQuery.setParameter("theData", name);
        return findByNameQuery.getResultList();
    }

    @Override
    public List<Student> findAll() {
        TypedQuery<Student> theQuery = entityManager.createQuery("FROM Student", Student.class);
        return theQuery.getResultList();
    }

    @Override
    @Transactional
    public int updateStudent(String name, String oldName) {
        System.out.println(name + " " + oldName);
        Query theQuery = entityManager.createQuery("UPDATE Student SET firstName = :newName where firstName = :oldName");
        theQuery.setParameter("newName", name);
        theQuery.setParameter("oldName", oldName);
        return theQuery.executeUpdate();
    }

    @Override
    @Transactional
    public void deleteStudent(int id) {
        Student student = entityManager.find(Student.class, id);
        entityManager.remove(student);
    }
}
