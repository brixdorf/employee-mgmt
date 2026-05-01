package com.app.controller;

import com.app.entity.Employee;
import com.app.service.DepartmentService;
import com.app.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @Autowired
    private DepartmentService departmentService;

    // LIST employees using custom inner join query
    @GetMapping
    public String listEmployees(Model model) {
        model.addAttribute("employeeDetails", employeeService.getAllEmployeeDetails());
        return "employee/list";
    }

    // SHOW add form
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("employee", new Employee());
        model.addAttribute("departments", departmentService.getAllDepartments());
        return "employee/add";
    }

    // HANDLE add form submission
    @PostMapping("/add")
    public String addEmployee(@Valid @ModelAttribute("employee") Employee employee,
                              BindingResult result,
                              RedirectAttributes redirectAttributes,
                              Model model) {
        if (result.hasErrors()) {
            model.addAttribute("departments", departmentService.getAllDepartments());
            return "employee/add";
        }
        try {
            employeeService.saveEmployee(employee);
            redirectAttributes.addFlashAttribute("successMsg", "Employee added successfully!");
            return "redirect:/employees";
        } catch (DataIntegrityViolationException e) {
            model.addAttribute("errorMsg", e.getMessage());
            model.addAttribute("departments", departmentService.getAllDepartments());
            return "employee/add";
        }
    }

    // SHOW edit form
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Employee emp = employeeService.getEmployeeById(id)
            .orElseThrow(() -> new RuntimeException("Employee not found"));
        model.addAttribute("employee", emp);
        model.addAttribute("departments", departmentService.getAllDepartments());
        return "employee/edit";
    }

    // HANDLE edit form submission
    @PostMapping("/edit/{id}")
    public String updateEmployee(@PathVariable Long id,
                                 @Valid @ModelAttribute("employee") Employee employee,
                                 BindingResult result,
                                 RedirectAttributes redirectAttributes,
                                 Model model) {
        if (result.hasErrors()) {
            model.addAttribute("departments", departmentService.getAllDepartments());
            return "employee/edit";
        }
        employeeService.updateEmployee(id, employee);
        redirectAttributes.addFlashAttribute("successMsg", "Employee updated successfully!");
        return "redirect:/employees";
    }
}
