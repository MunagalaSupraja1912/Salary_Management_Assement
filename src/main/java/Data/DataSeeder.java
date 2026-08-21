package Data;

import Data.model.Employee;
import Data.repository.EmployeeRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Component
public class DataSeeder implements CommandLineRunner {

    private final EmployeeRepository repository;

    public DataSeeder(EmployeeRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) throws Exception {
        if (repository.count() < 1000) {
            System.out.println("Seeding 10,000 employee records into Database...");

            String[] departments = {"Engineering", "HR", "Sales", "Marketing", "Finance"};
            String[] countries = {"USA", "India", "UK", "Germany", "Japan"};
            String[] firstNames = {"Raju", "Anusha", "Suresh", "Priya", "Rahul", "Sneha", "Vikram", "Kavya", "Amit", "Divya"};
            String[] lastNames = {"Reddy", "Sharma", "Verma", "Patel", "Rao", "Nair", "Singh", "Kumar"};

            Random random = new Random();
            List<Employee> employees = new ArrayList<>();

            for (int i = 1; i <= 10000; i++) {
                String name = firstNames[random.nextInt(firstNames.length)] + " " + lastNames[random.nextInt(lastNames.length)];
                double salary = 30000 + (150000 - 30000) * random.nextDouble();
                String dept = departments[random.nextInt(departments.length)];
                String country = countries[random.nextInt(countries.length)];

                employees.add(new Employee(name, Math.round(salary * 100.0) / 100.0, dept, country));

                if (i % 1000 == 0) {
                    repository.saveAll(employees);
                    employees.clear();
                    System.out.println("Inserted " + i + " records...");
                }
            }
            System.out.println("Successfully seeded 10,000 records!");
        }
    }
}
