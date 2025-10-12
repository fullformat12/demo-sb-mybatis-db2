package bimatlaptrinh.com.db2demo.controller;

import bimatlaptrinh.com.db2demo.entity.Employee;
import bimatlaptrinh.com.db2demo.service.EmployeeService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping
    public List<Employee> getAllEmployees() {
        return employeeService.getAllEmployees();
    }
    @GetMapping("/search")
    public List<Employee> searchEmployees(@RequestParam(required = false) String keyword) {
        return employeeService.searchEmployees(keyword);
    }
}
