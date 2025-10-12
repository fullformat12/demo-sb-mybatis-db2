package bimatlaptrinh.com.db2demo.mapper;

import bimatlaptrinh.com.db2demo.entity.Employee;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface EmployeeMapper {

    List<Employee> findAll();
    List<Employee> searchEmployees(String keyword);
}
