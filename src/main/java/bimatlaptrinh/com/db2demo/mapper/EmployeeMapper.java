package bimatlaptrinh.com.db2demo.mapper;

import bimatlaptrinh.com.db2demo.entity.Employee;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface EmployeeMapper {

    List<Employee> findAll();
    List<Employee> searchEmployees(String keyword);
    List<Employee> findForReport(@Param("name") String name, @Param("dept") String dept);
}
