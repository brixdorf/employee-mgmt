package com.app.repository;

import com.app.entity.Employee;
import com.app.entity.EmployeeDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    boolean existsByEmail(String email);

    // Custom JPQL query performing INNER JOIN between Employee and Department
    @Query("SELECT new com.app.entity.EmployeeDetails(" +
           "e.id, e.name, e.email, e.designation, e.salary, d.name, d.location) " +
           "FROM Employee e INNER JOIN e.department d")
    List<EmployeeDetails> fetchAllEmployeeDetails();

    // Find employees by department
    List<Employee> findByDepartmentId(Long departmentId);
}
