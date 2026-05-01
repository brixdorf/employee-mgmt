package com.app;

import com.app.entity.Department;
import com.app.entity.Employee;
import com.app.repository.DepartmentRepository;
import com.app.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private DepartmentRepository departmentRepository;

    @Autowired
    private EmployeeRepository employeeRepository;

    @Override
    public void run(String... args) {
        // Create 10 Departments
        Department engineering = departmentRepository.save(new Department("Engineering", "Bengaluru", "Ravi Kumar"));
        Department hr = departmentRepository.save(new Department("Human Resources", "Mumbai", "Priya Sharma"));
        Department finance = departmentRepository.save(new Department("Finance", "Delhi", "Amit Verma"));
        Department marketing = departmentRepository.save(new Department("Marketing", "Pune", "Sneha Joshi"));
        Department operations = departmentRepository.save(new Department("Operations", "Chennai", "Kiran Rao"));
        Department it = departmentRepository.save(new Department("IT Support", "Hyderabad", "Deepak Nair"));
        Department legal = departmentRepository.save(new Department("Legal", "Kolkata", "Neha Gupta"));
        Department rnd = departmentRepository.save(new Department("R&D", "Bengaluru", "Suresh Pillai"));
        Department sales = departmentRepository.save(new Department("Sales", "Ahmedabad", "Rahul Mehta"));
        Department logistics = departmentRepository.save(new Department("Logistics", "Jaipur", "Meena Iyer"));

        // Create 10 Employees
        employeeRepository.save(new Employee("Arjun Reddy", "arjun.reddy@company.com", "Senior Engineer", 95000, engineering));
        employeeRepository.save(new Employee("Divya Menon", "divya.menon@company.com", "HR Manager", 72000, hr));
        employeeRepository.save(new Employee("Siddharth Kaul", "sid.kaul@company.com", "Financial Analyst", 80000, finance));
        employeeRepository.save(new Employee("Tanya Bose", "tanya.bose@company.com", "Marketing Lead", 68000, marketing));
        employeeRepository.save(new Employee("Vikram Singh", "vikram.singh@company.com", "Operations Head", 90000, operations));
        employeeRepository.save(new Employee("Pooja Nambiar", "pooja.nambiar@company.com", "IT Engineer", 65000, it));
        employeeRepository.save(new Employee("Rohit Chandra", "rohit.chandra@company.com", "Legal Counsel", 85000, legal));
        employeeRepository.save(new Employee("Ananya Das", "ananya.das@company.com", "Research Scientist", 92000, rnd));
        employeeRepository.save(new Employee("Kabir Ahuja", "kabir.ahuja@company.com", "Sales Executive", 60000, sales));
        employeeRepository.save(new Employee("Lakshmi Priya", "lakshmi.priya@company.com", "Logistics Coordinator", 58000, logistics));

        System.out.println("✅ Database populated with 10 departments and 10 employees.");
    }
}
