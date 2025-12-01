package net.javaguides.ems_backend.repository;
import jakarta.transaction.Transactional;
import net.javaguides.ems_backend.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
@Transactional

public interface EmployeeRepository extends JpaRepository<Employee,Long> {


}
