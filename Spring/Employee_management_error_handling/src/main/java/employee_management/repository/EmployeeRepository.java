package employee_management.repository;

import employee_management.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

    @Query("SELECT s FROM Employee s WHERE s.firstName= :name")
    Employee findByCustomQuery(@Param("name") String name);
}
