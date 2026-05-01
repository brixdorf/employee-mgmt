package com.app.controller;

import com.app.entity.Department;
import com.app.service.DepartmentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/departments")
public class DepartmentController {

    @Autowired
    private DepartmentService departmentService;

    // LIST all departments
    @GetMapping
    public String listDepartments(Model model) {
        model.addAttribute("departments", departmentService.getAllDepartments());
        return "department/list";
    }

    // SHOW add form
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("department", new Department());
        return "department/add";
    }

    // HANDLE add form submission
    @PostMapping("/add")
    public String addDepartment(@Valid @ModelAttribute("department") Department department,
                                BindingResult result,
                                RedirectAttributes redirectAttributes,
                                Model model) {
        if (result.hasErrors()) {
            return "department/add";
        }
        try {
            departmentService.saveDepartment(department);
            redirectAttributes.addFlashAttribute("successMsg", "Department added successfully!");
            return "redirect:/departments";
        } catch (DataIntegrityViolationException e) {
            model.addAttribute("errorMsg", e.getMessage());
            return "department/add";
        }
    }

    // SHOW edit form
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Department dept = departmentService.getDepartmentById(id)
            .orElseThrow(() -> new RuntimeException("Department not found"));
        model.addAttribute("department", dept);
        return "department/edit";
    }

    // HANDLE edit form submission
    @PostMapping("/edit/{id}")
    public String updateDepartment(@PathVariable Long id,
                                   @Valid @ModelAttribute("department") Department department,
                                   BindingResult result,
                                   RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "department/edit";
        }
        departmentService.updateDepartment(id, department);
        redirectAttributes.addFlashAttribute("successMsg", "Department updated successfully!");
        return "redirect:/departments";
    }
}
