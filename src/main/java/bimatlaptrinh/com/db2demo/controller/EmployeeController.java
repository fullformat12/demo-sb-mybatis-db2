package bimatlaptrinh.com.db2demo.controller;

import bimatlaptrinh.com.db2demo.entity.Employee;
import bimatlaptrinh.com.db2demo.service.EmployeeService;
import bimatlaptrinh.com.db2demo.service.ReportService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService employeeService;
    private final ReportService reportService;

    public EmployeeController(EmployeeService employeeService, ReportService reportService) {
        this.employeeService = employeeService;
        this.reportService = reportService;
    }

    @GetMapping
    public List<Employee> getAllEmployees() {
        return employeeService.getAllEmployees();
    }
    @GetMapping("/search")
    public List<Employee> searchEmployees(@RequestParam(required = false) String keyword) {
        return employeeService.searchEmployees(keyword);
    }

    @GetMapping("/report")
    public ResponseEntity<byte[]> downloadReport(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String dept) {

        byte[] pdf = reportService.exportEmployeePdf(name, dept);

        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_PDF)
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"EmployeeReport.pdf\"")
                .body(pdf);
    }

    @GetMapping("/report/view")
    public ResponseEntity<byte[]> viewReport(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String dept) {

        byte[] pdf = reportService.exportEmployeePdf(name, dept);

        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_PDF)
                .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"EmployeeReport.pdf\"")
                .body(pdf);
    }

    @GetMapping("/export-excel")
    public ResponseEntity<byte[]> exportExcel(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String dept) {

        byte[] excel = reportService.exportEmployeeExcel(name, dept);

        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(
                        "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"))
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"EmployeeReport.xlsx\"")
                .body(excel);
    }

}
