package Data.repository;

import Data.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long>, JpaSpecificationExecutor<Employee> {

    // Database lonchi average salary calculation
    @Query("SELECT AVG(e.salary) FROM Employee e")
    Double getAverageSalary();

    // Highest salary calculation
    @Query("SELECT MAX(e.salary) FROM Employee e")
    Double getMaxSalary();

    // Lowest salary calculation
    @Query("SELECT MIN(e.salary) FROM Employee e")
    Double getMinSalary();

    // 10,000 employees total salary spend sum
    @Query("SELECT SUM(e.salary) FROM Employee e")
    Double getTotalPayroll();
}
