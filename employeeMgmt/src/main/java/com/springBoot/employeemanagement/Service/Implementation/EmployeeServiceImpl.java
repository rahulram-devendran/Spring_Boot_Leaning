package com.springBoot.employeemanagement.Service.Implementation;

import com.springBoot.employeemanagement.DTO.EmployeeRequest;
import com.springBoot.employeemanagement.DTO.EmployeeResponse;
import com.springBoot.employeemanagement.Entity.Employee;
import com.springBoot.employeemanagement.Exception.EmployeeNotFoundException;
import com.springBoot.employeemanagement.Mapper.EmployeeMapper;
import com.springBoot.employeemanagement.Repository.EmployeeRepository;
import com.springBoot.employeemanagement.Service.EmployeeService;
import org.springframework.context.annotation.Scope;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

import java.math.BigDecimal;
import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final EmployeeMapper employeeMapper;
    public EmployeeServiceImpl(EmployeeRepository employeeRepository, EmployeeMapper employeeMapper) {
        this.employeeRepository = employeeRepository;
        this.employeeMapper = employeeMapper;
    }

    @Override
    public EmployeeResponse createEmployee(EmployeeRequest employeeRequest) {
        Employee employee = employeeMapper.toEmployee(employeeRequest);
        return employeeMapper.toEmployeeResponse(employeeRepository.save(employee));
    }

    @Override
    public Page<EmployeeResponse> getAllEmployees(Pageable pageable) {
       Page<Employee> employeePage = employeeRepository.findAll(pageable);
       return employeePage.map(employeeMapper::toEmployeeResponse);
    }

    @Override
    public EmployeeResponse getEmployeeById(Long id) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() ->
                        new EmployeeNotFoundException(
                                "Employee with ID " + id + " not found"
                        )
                );
        return employeeMapper.toEmployeeResponse(employee);
    }

    @Override
    public EmployeeResponse updateEmployee(Long id, EmployeeRequest employeeRequest) {
        Employee ee = employeeRepository.findById(id)
                .orElseThrow(() ->
                        new EmployeeNotFoundException(
                                "Employee with ID " + id + " not found"
                        )
                );

        if(employeeRequest.firstName()!=null) {
            ee.setFirstName(employeeRequest.firstName());
        }
        if(employeeRequest.lastName()!=null){
            ee.setLastName(employeeRequest.lastName());
        }
        if(employeeRequest.email()!=null){
            ee.setEmail(employeeRequest.email());
        }
        if(employeeRequest.department()!=null){
            ee.setDepartment(employeeRequest.department());
        }
        if(employeeRequest.designation()!=null){
            ee.setDesignation(employeeRequest.designation());
        }
        if(employeeRequest.salary()!=null
                && (ee.getSalary()==null ||
                employeeRequest.salary().compareTo(ee.getSalary())!=0)){
            ee.setSalary(employeeRequest.salary());
        }
        if(employeeRequest.joiningDate()!=null &&
        !employeeRequest.joiningDate().equals(ee.getJoiningDate())){
            ee.setJoiningDate(employeeRequest.joiningDate());
        }
        if(employeeRequest.active()!=null &&
                !employeeRequest.active().equals(ee.getActive())){
            ee.setActive(employeeRequest.active());
        }

        return employeeMapper.toEmployeeResponse(employeeRepository.save(ee));
    }

    @Override
    public String deleteEmployee(Long id) {
        Employee e1 = employeeRepository.findById(id)
                .orElseThrow(() ->
                        new EmployeeNotFoundException(
                                "Employee with ID " + id + " not found"
                        )
                );
        String name = e1.getFirstName()+" "+e1.getLastName();
        employeeRepository.delete(e1);
        return "Employee "+name+" [id:"+id+"] deleted";
    }

    @Override
    public Page<EmployeeResponse> searchByDepartment(String department,
                                              Pageable pageable){
        Page<Employee> employeesPage =
                employeeRepository.findByDepartmentIgnoreCase(department,pageable);

        return employeesPage.map(employeeMapper::toEmployeeResponse);
    }

    public Page<EmployeeResponse> searchBySalary(BigDecimal salary, Pageable pageable){
        Page<Employee> employeePage =
                employeeRepository.findBySalaryGreaterThanEqual(salary,pageable);
        return employeePage.map(employeeMapper::toEmployeeResponse);
    }

    public Page<EmployeeResponse> searchBySalaryAndDepartment(
            String department,
            BigDecimal salary,
            Pageable pageable
    ){
        Page<Employee> employees =
                employeeRepository.findByDepartmentIgnoreCaseAndSalaryGreaterThanEqual(
                        department,
                        salary,
                        pageable
                );

        return  employees.map(employeeMapper::toEmployeeResponse);
    }
}
