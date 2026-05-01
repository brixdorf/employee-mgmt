package com.app.service;

import com.app.entity.Department;
import com.app.entity.Employee;
import com.app.entity.EmployeeDetails;
import com.app.repository.EmployeeRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DataIntegrityViolationException;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class EmployeeServiceTest {

    @Mock
    private EmployeeRepository employeeRepository;

    @InjectMocks
    private EmployeeService employeeService;

    private Employee sampleEmployee;
    private Department sampleDept;

    @BeforeEach
    void setUp() {
        sampleDept = new Department("Engineering", "Bengaluru", "Ravi Kumar");
        sampleDept.setId(1L);

        sampleEmployee = new Employee("Arjun Reddy", "arjun@company.com",
                                      "Senior Engineer", 95000, sampleDept);
        sampleEmployee.setId(1L);
    }

    @Test
    void testGetAllEmployees_ReturnsList() {
        when(employeeRepository.findAll()).thenReturn(Arrays.asList(sampleEmployee));
        List<Employee> result = employeeService.getAllEmployees();
        assertEquals(1, result.size());
        assertEquals("Arjun Reddy", result.get(0).getName());
    }

    @Test
    void testGetEmployeeById_Found() {
        when(employeeRepository.findById(1L)).thenReturn(Optional.of(sampleEmployee));
        Optional<Employee> result = employeeService.getEmployeeById(1L);
        assertTrue(result.isPresent());
        assertEquals("arjun@company.com", result.get().getEmail());
    }

    @Test
    void testGetEmployeeById_NotFound() {
        when(employeeRepository.findById(99L)).thenReturn(Optional.empty());
        Optional<Employee> result = employeeService.getEmployeeById(99L);
        assertFalse(result.isPresent());
    }

    @Test
    void testSaveEmployee_Success() {
        when(employeeRepository.existsByEmail("arjun@company.com")).thenReturn(false);
        when(employeeRepository.save(sampleEmployee)).thenReturn(sampleEmployee);
        Employee saved = employeeService.saveEmployee(sampleEmployee);
        assertNotNull(saved);
        assertEquals("Arjun Reddy", saved.getName());
    }

    @Test
    void testSaveEmployee_ThrowsOnDuplicateEmail() {
        when(employeeRepository.existsByEmail("arjun@company.com")).thenReturn(true);
        assertThrows(DataIntegrityViolationException.class, () -> {
            employeeService.saveEmployee(sampleEmployee);
        });
    }

    @Test
    void testUpdateEmployee_Success() {
        Employee updated = new Employee("Arjun Updated", "arjun@company.com",
                                        "Lead Engineer", 110000, sampleDept);
        when(employeeRepository.findById(1L)).thenReturn(Optional.of(sampleEmployee));
        when(employeeRepository.save(any(Employee.class))).thenReturn(sampleEmployee);
        Employee result = employeeService.updateEmployee(1L, updated);
        assertNotNull(result);
        verify(employeeRepository).save(any(Employee.class));
    }

    @Test
    void testUpdateEmployee_NotFound_ThrowsException() {
        when(employeeRepository.findById(99L)).thenReturn(Optional.empty());
        assertThrows(RuntimeException.class, () -> {
            employeeService.updateEmployee(99L, sampleEmployee);
        });
    }

    @Test
    void testGetAllEmployeeDetails_ReturnsInnerJoinResult() {
        EmployeeDetails details = new EmployeeDetails(1L, "Arjun Reddy",
                "arjun@company.com", "Senior Engineer", 95000, "Engineering", "Bengaluru");
        when(employeeRepository.fetchAllEmployeeDetails()).thenReturn(Arrays.asList(details));
        List<EmployeeDetails> result = employeeService.getAllEmployeeDetails();
        assertEquals(1, result.size());
        assertEquals("Engineering", result.get(0).getDepartmentName());
    }
}
