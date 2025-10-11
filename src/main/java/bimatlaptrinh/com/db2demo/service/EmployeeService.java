package bimatlaptrinh.com.db2demo.service;

import bimatlaptrinh.com.db2demo.entity.Employee;
import bimatlaptrinh.com.db2demo.mapper.EmployeeMapper;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EmployeeService {
    private final EmployeeMapper employeeMapper;

    public EmployeeService(EmployeeMapper employeeMapper) {
        this.employeeMapper = employeeMapper;
    }

    public List<Employee> getAllEmployees() {
        System.out.println("EmployeeMapper instance: " + employeeMapper.getClass().getName());
        return employeeMapper.findAll();
    }
}

