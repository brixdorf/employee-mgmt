package com.app.service;

import com.app.entity.Department;
import com.app.repository.DepartmentRepository;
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
public class DepartmentServiceTest {

    @Mock
    private DepartmentRepository departmentRepository;

    @InjectMocks
    private DepartmentService departmentService;

    private Department sampleDept;

    @BeforeEach
    void setUp() {
        sampleDept = new Department("Engineering", "Bengaluru", "Ravi Kumar");
        sampleDept.setId(1L);
    }

    @Test
    void testGetAllDepartments_ReturnsList() {
        when(departmentRepository.findAll()).thenReturn(Arrays.asList(sampleDept));
        List<Department> result = departmentService.getAllDepartments();
        assertEquals(1, result.size());
        assertEquals("Engineering", result.get(0).getName());
        verify(departmentRepository, times(1)).findAll();
    }

    @Test
    void testGetDepartmentById_Found() {
        when(departmentRepository.findById(1L)).thenReturn(Optional.of(sampleDept));
        Optional<Department> result = departmentService.getDepartmentById(1L);
        assertTrue(result.isPresent());
        assertEquals("Engineering", result.get().getName());
    }

    @Test
    void testGetDepartmentById_NotFound() {
        when(departmentRepository.findById(99L)).thenReturn(Optional.empty());
        Optional<Department> result = departmentService.getDepartmentById(99L);
        assertFalse(result.isPresent());
    }

    @Test
    void testSaveDepartment_Success() {
        when(departmentRepository.existsByName("Engineering")).thenReturn(false);
        when(departmentRepository.save(sampleDept)).thenReturn(sampleDept);
        Department saved = departmentService.saveDepartment(sampleDept);
        assertNotNull(saved);
        assertEquals("Engineering", saved.getName());
    }

    @Test
    void testSaveDepartment_ThrowsOnDuplicate() {
        when(departmentRepository.existsByName("Engineering")).thenReturn(true);
        assertThrows(DataIntegrityViolationException.class, () -> {
            departmentService.saveDepartment(sampleDept);
        });
    }

    @Test
    void testUpdateDepartment_Success() {
        Department updated = new Department("Engineering Updated", "Pune", "New Manager");
        when(departmentRepository.findById(1L)).thenReturn(Optional.of(sampleDept));
        when(departmentRepository.save(any(Department.class))).thenReturn(sampleDept);
        Department result = departmentService.updateDepartment(1L, updated);
        assertNotNull(result);
        verify(departmentRepository).save(any(Department.class));
    }

    @Test
    void testUpdateDepartment_NotFound_ThrowsException() {
        when(departmentRepository.findById(99L)).thenReturn(Optional.empty());
        assertThrows(RuntimeException.class, () -> {
            departmentService.updateDepartment(99L, sampleDept);
        });
    }
}
