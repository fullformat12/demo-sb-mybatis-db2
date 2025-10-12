package bimatlaptrinh.com.db2demo.service;

import bimatlaptrinh.com.db2demo.entity.Employee;
import bimatlaptrinh.com.db2demo.mapper.EmployeeMapper;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class EmployeeService {
    private final EmployeeMapper employeeMapper;

    public EmployeeService(EmployeeMapper employeeMapper) {
        this.employeeMapper = employeeMapper;
    }

    public List<Employee> getAllEmployees() {
        return employeeMapper.findAll();
    }
    public List<Employee> searchEmployees(String keyword) {
        if(keyword ==null || keyword.isBlank()){
            return employeeMapper.findAll();
        }
        return employeeMapper.searchEmployees(keyword);
    }

}

