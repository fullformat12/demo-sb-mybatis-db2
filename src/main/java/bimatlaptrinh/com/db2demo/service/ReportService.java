package bimatlaptrinh.com.db2demo.service;

import bimatlaptrinh.com.db2demo.entity.Employee;
import bimatlaptrinh.com.db2demo.mapper.EmployeeMapper;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ReportService {

    private final EmployeeMapper employeeMapper;
    private final ResourceLoader resourceLoader;

    public ReportService(EmployeeMapper employeeMapper, ResourceLoader resourceLoader) {
        this.employeeMapper = employeeMapper;
        this.resourceLoader = resourceLoader;
    }

    public byte[] exportEmployeePdf(String name, String dept) {
        try {
            // 1. Lấy dữ liệu từ DB2
            List<Employee> employees = employeeMapper.findForReport(name, dept);

            // 2. Tạo nguồn dữ liệu Jasper
            JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(employees);

            // 3. Nạp file báo cáo
            Resource resource = resourceLoader.getResource("classpath:reports/EmployeeReport.jrxml");
            JasperReport jasperReport = JasperCompileManager.compileReport(resource.getInputStream());

            // 4. Truyền tham số (phải là Map có thể ghi)
            Map<String, Object> params = new HashMap<>();
            params.put("REPORT_TITLE", "Danh sách nhân viên");

            // 5. Sinh JasperPrint
            JasperPrint print = JasperFillManager.fillReport(jasperReport, params, dataSource);

            // 6. Xuất ra PDF
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            JasperExportManager.exportReportToPdfStream(print, out);

            return out.toByteArray();

        } catch (Exception e) {
            throw new RuntimeException("Lỗi khi xuất báo cáo", e);
        }
    }
}
