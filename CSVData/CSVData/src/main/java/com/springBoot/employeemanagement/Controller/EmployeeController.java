package com.springBoot.employeemanagement.Controller;

import com.springBoot.employeemanagement.DTO.EmployeeRequest;
import com.springBoot.employeemanagement.DTO.EmployeeRequestCSV;
import com.springBoot.employeemanagement.DTO.EmployeeResponse;
import com.springBoot.employeemanagement.Entity.Employee;
import com.springBoot.employeemanagement.Service.EmployeeCSVService;
import com.springBoot.employeemanagement.Service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/employee")
public class EmployeeController {
    private final EmployeeService employeeService;
    private final EmployeeCSVService employeeCSVService;

    public EmployeeController(EmployeeService employeeService, EmployeeCSVService employeeCSVService) {
        this.employeeService = employeeService;
        this.employeeCSVService = employeeCSVService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EmployeeResponse createEmployee(@Valid @RequestBody EmployeeRequest employeeRequest){
        return employeeService.createEmployee(employeeRequest);
    }

    @PostMapping("/upload-csv")
    public ResponseEntity<List<EmployeeRequestCSV>> uploadCSVEmpl(
            @RequestParam("file") MultipartFile file){
        List<EmployeeRequestCSV> employeeRequestCSVList = employeeCSVService.convertCSVList(file);
        return ResponseEntity.status(HttpStatus.FOUND).body(employeeRequestCSVList);
    }

    @GetMapping
    public Page<EmployeeResponse> getAllEmployees(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction
    ){
        Sort sort = "desc".equalsIgnoreCase(direction)?
                Sort.by(sortBy).descending():Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page,size,sort);
        return employeeService.getAllEmployees(pageable);
    }

    @GetMapping("/search")
    public Page<EmployeeResponse> searchByDepartment(
            @RequestParam String department,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String order
    ){
        Sort sort = "desc".equalsIgnoreCase(order)?
                Sort.by(sortBy).descending():Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page,size,sort);
        return employeeService.searchByDepartment(department,pageable);
    }

    @GetMapping("/search/salary")
    public Page<EmployeeResponse> searchBySalary(
            @RequestParam BigDecimal minsalary,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String order
    ){
        Sort sort = "asc".equalsIgnoreCase(order)? Sort.by(sortBy).ascending() :
                Sort.by(sortBy).descending();

        Pageable pageable = PageRequest.of(page,size,sort);
        return employeeService.searchBySalary(minsalary,pageable);
    }

    @GetMapping("/search/salaryAndDept")
    public Page<EmployeeResponse> searchBySalaryAndDepartment(
            @RequestParam BigDecimal minsalary,
            @RequestParam String department,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "asc") String order,
            @RequestParam(defaultValue = "id") String sortBy
    ){
        Sort sort = "asc".equalsIgnoreCase(order)? Sort.by(sortBy).ascending() :
                Sort.by(sortBy).descending();

        Pageable pageable = PageRequest.of(page,size,sort);

        return employeeService.searchBySalaryAndDepartment(
                department,
                minsalary   ,
                pageable
        );
    }

    @GetMapping("/{id}")
    public EmployeeResponse getEmployeeById(@PathVariable("id") Long id){
        return employeeService.getEmployeeById(id);
    }

    @PutMapping("/{id}")
    public EmployeeResponse updateEmployee(
            @PathVariable("id") Long id,@Valid @RequestBody EmployeeRequest employeeRequest){
        return employeeService.updateEmployee(id,employeeRequest);
    }

    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable("id") Long id){
        return employeeService.deleteEmployee(id);
    }
}
