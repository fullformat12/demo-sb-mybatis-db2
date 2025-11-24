package bimatlaptrinh.com.db2demo.service;

import bimatlaptrinh.com.db2demo.entity.Employee;
import bimatlaptrinh.com.db2demo.mapper.EmployeeMapper;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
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

    public byte[] exportEmployeeExcel(String name, String dept) {
        try {
            // 1. Lấy dữ liệu từ DB2 qua MyBatis
            List<Employee> employees = employeeMapper.findForReport(name, dept);

            // 2. Tạo workbook Excel
            XSSFWorkbook workbook = new XSSFWorkbook();
            XSSFSheet sheet = workbook.createSheet("Employees");

            // 3. Tạo header row
            Row header = sheet.createRow(0);
            header.createCell(0).setCellValue("Name");
            header.createCell(1).setCellValue("Department");
            header.createCell(2).setCellValue("Salary");
            header.createCell(3).setCellValue("Join Date");

            // 4. Fill dữ liệu từng dòng
            int rowIndex = 1;
            for (Employee e : employees) {
                Row row = sheet.createRow(rowIndex++);
                row.createCell(0).setCellValue(e.getName());
                row.createCell(1).setCellValue(e.getDepartment());
                row.createCell(2).setCellValue(
                        e.getSalary() != null ? e.getSalary().doubleValue() : 0
                );
                row.createCell(3).setCellValue(
                        e.getJoinDate() != null ? e.getJoinDate().toString() : ""
                );
            }

            // 5. Resize cột đẹp hơn
            for (int i = 0; i < 4; i++) {
                sheet.autoSizeColumn(i);
            }

            // 6. Xuất ra byte[]
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            workbook.write(out);
            workbook.close();

            return out.toByteArray();

        } catch (Exception e) {
            throw new RuntimeException("Lỗi khi xuất Excel", e);
        }
    }

}
