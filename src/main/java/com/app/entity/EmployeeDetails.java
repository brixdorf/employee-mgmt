package com.app.entity;

public class EmployeeDetails {
    private Long employeeId;
    private String employeeName;
    private String email;
    private String designation;
    private double salary;
    private String departmentName;
    private String location;

    public EmployeeDetails(Long employeeId, String employeeName, String email,
                           String designation, double salary,
                           String departmentName, String location) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.email = email;
        this.designation = designation;
        this.salary = salary;
        this.departmentName = departmentName;
        this.location = location;
    }

    public Long getEmployeeId() { return employeeId; }
    public String getEmployeeName() { return employeeName; }
    public String getEmail() { return email; }
    public String getDesignation() { return designation; }
    public double getSalary() { return salary; }
    public String getDepartmentName() { return departmentName; }
    public String getLocation() { return location; }
}
