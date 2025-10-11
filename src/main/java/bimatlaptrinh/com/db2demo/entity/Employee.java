package bimatlaptrinh.com.db2demo.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Employee {
    private Integer id;
    private String name;
    private String department;
    private BigDecimal salary;
    private LocalDate joinDate;

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public BigDecimal getSalary() {
        return salary;
    }

    public LocalDate getJoinDate() {
        return joinDate;
    }
}
