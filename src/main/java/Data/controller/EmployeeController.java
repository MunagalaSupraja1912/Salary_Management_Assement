package Data.controller;

import Data.model.Employee;
import Data.repository.EmployeeRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeRepository repository;

    public EmployeeController(EmployeeRepository repository) {
        this.repository = repository;
    }

    // Save Data (POST)
    @PostMapping
    public Employee createEmployee(@RequestBody Employee employee) {
        return repository.save(employee);
    }

    // Get Paginated Employees (GET)
    @GetMapping
    public Page<Employee> getAllEmployees(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Pageable pageable = PageRequest.of(page, size);
        return repository.findAll(pageable);
    }

    // Delete Employee by ID
    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable Long id) {
        repository.deleteById(id);
        return "Employee deleted with id: " + id;
    }

    // Update Employee by ID
    @PutMapping("/{id}")
    public Employee updateEmployee(@PathVariable Long id, @RequestBody Employee employeeDetails) {
        Employee employee = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));

        employee.setName(employeeDetails.getName());
        employee.setSalary(employeeDetails.getSalary());
        employee.setDepartment(employeeDetails.getDepartment());
        employee.setCountry(employeeDetails.getCountry());

        return repository.save(employee);
    }

    // HR Analytics Summary Endpoint
    @GetMapping("/analytics")
    public java.util.Map<String, Object> getAnalytics() {
        java.util.Map<String, Object> stats = new java.util.HashMap<>();
        stats.put("totalEmployees", repository.count());
        stats.put("averageSalary", repository.getAverageSalary());
        stats.put("maxSalary", repository.getMaxSalary());
        stats.put("minSalary", repository.getMinSalary());
        stats.put("totalPayroll", repository.getTotalPayroll());
        return stats;
    }
}