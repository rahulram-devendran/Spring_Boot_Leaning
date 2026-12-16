package com.springBoot.employeemanagement.Service.Implementation;

import com.springBoot.employeemanagement.DTO.EmployeeRequest;
import com.springBoot.employeemanagement.DTO.EmployeeResponse;
import com.springBoot.employeemanagement.Entity.Employee;
import com.springBoot.employeemanagement.Exception.EmployeeNotFoundException;
import com.springBoot.employeemanagement.Mapper.EmployeeMapper;
import com.springBoot.employeemanagement.Repository.EmployeeRepository;
import com.springBoot.employeemanagement.Service.EmployeeService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import static org.mockito.BDDMockito.given;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceImplTest {

    @Mock
    private EmployeeRepository employeeRepository;

    @Mock
    private EmployeeMapper employeeMapper;

    @InjectMocks
    private EmployeeServiceImpl employeeServiceImpl;

    @BeforeEach
    void setUp() {
    }

    @Test
    void createEmployee() {
        EmployeeRequest employeeRequest = new EmployeeRequest(
                "Arun",
                "Kumar",
                "arun@example.com",
                "Engineering",
                "Java Developer",
                BigDecimal.valueOf(50000),
                LocalDate.now(),
                true
        );

        Employee employee = Employee.builder()
                .id(1L)
                .firstName("Arun")
                .lastName("Kumar")
                .email("arun@example.com")
                .department("Engineering")
                .designation("Java Developer")
                .salary(BigDecimal.valueOf(50000))
                .joiningDate(employeeRequest.joiningDate())
                .active(true)
                .build();

        EmployeeResponse employeeResponse = new EmployeeResponse(
                1L,
                "Arun",
                "Kumar",
                "arun@example.com",
                "Engineering",
                "Java Developer",
                BigDecimal.valueOf(50000),
                employeeRequest.joiningDate(),
                true,
                LocalDateTime.now(),
                LocalDateTime.now()
        );

        when(employeeMapper.toEmployee(employeeRequest))
                .thenReturn(employee);

        when(employeeRepository.save(employee))
                .thenReturn(employee);

        when(employeeMapper.toEmployeeResponse(employee))
                .thenReturn(employeeResponse);

        EmployeeResponse actualResponse =
                employeeServiceImpl.createEmployee(employeeRequest);

        assertNotNull(actualResponse);

        assertEquals(1l,actualResponse.id());
        assertEquals("Arun",actualResponse.firstName());
        assertEquals("Kumar",actualResponse.lastName());

        verify(employeeRepository).save(employee);
        verify(employeeMapper,times(1)).toEmployee(employeeRequest);
        verify(employeeMapper).toEmployeeResponse(employee);
    }

    @Test
    void getAllEmployees() {

        Pageable pageable = PageRequest.of(0,10);

        Employee employee = Employee.builder()
                .id(1L)
                .firstName("Arun")
                .lastName("Kumar")
                .email("arun@example.com")
                .build();

        EmployeeResponse employeeResponse = new EmployeeResponse(
                1L, "Arun", "Kumar", "arun@example.com",
                null, null, null, null, null, null, null
        );

        Page<Employee> employeePage = new PageImpl<>(List.of(employee));

        when(employeeRepository.findAll(pageable)).thenReturn(employeePage);
        when(employeeMapper.toEmployeeResponse(employee)).thenReturn(employeeResponse);

        Page<EmployeeResponse> actualResponse =
                employeeServiceImpl.getAllEmployees(pageable);

        assertNotNull(actualResponse);
        assertEquals(1,actualResponse.getTotalElements());
        assertEquals(1,actualResponse.getContent().size());
        assertEquals("Arun",actualResponse.getContent().get(0)
                .firstName());

        verify(employeeRepository).findAll(pageable);
        verify(employeeMapper).toEmployeeResponse(employee);
    }

    @Test
    void getEmployeeById_WhenEmployeeDoesNotExist_ThrowsException() {

        when(employeeRepository.findById(100L)).thenReturn(Optional.empty());

        EmployeeNotFoundException exception =
                assertThrows(
                        EmployeeNotFoundException.class,
                        ()->employeeServiceImpl.getEmployeeById(100L)
                );

        assertEquals("Employee with ID 100 not found",exception.getMessage());

        verify(employeeRepository).findById(100L);
        verify(employeeMapper,never()).toEmployeeResponse(any(Employee.class));
    }

    @Test
    void getEmployeeById(){

        Employee employee = Employee.builder()
                .id(1L)
                .firstName("Arun")
                .lastName("Kumar")
                .email("arun@example.com")
                .department("Engineering")
                .designation("Java Developer")
                .salary(BigDecimal.valueOf(50000))
                .joiningDate(LocalDate.now())
                .active(true)
                .build();

        EmployeeResponse employeeResponse = new EmployeeResponse(
                1L,
                "Arun",
                "Kumar",
                "arun@example.com",
                "Engineering",
                "Java Developer",
                BigDecimal.valueOf(50000),
                employee.getJoiningDate(),
                true,
                LocalDateTime.now(),
                LocalDateTime.now()
        );

        when(employeeRepository.findById(1L)).thenReturn(Optional.of(employee));
        when(employeeMapper.toEmployeeResponse(employee)).thenReturn(employeeResponse);

        EmployeeResponse actualReponse = employeeServiceImpl.getEmployeeById(1L);

        assertNotNull(actualReponse);
        assertEquals(1L,actualReponse.id());

        verify(employeeRepository,times(1)).findById(1L);
        verify(employeeMapper).toEmployeeResponse(employee);
    }

    @Test
    void updateEmployee() {
        EmployeeRequest request = new EmployeeRequest(
                "Arun",
                "Kumar",
                "arun@example.com",
                "Engineering",
                "Java Developer",
                BigDecimal.valueOf(50000),
                LocalDate.now(),
                true
        );

        Employee employee = Employee.builder()
                .id(1L)
                .firstName("Arun")
                .lastName("Kumar")
                .email("arun@example.com")
                .department("Engineering")
                .designation("Java Developer")
                .salary(BigDecimal.valueOf(50000))
                .joiningDate(request.joiningDate())
                .active(true)
                .build();

        EmployeeResponse response = new EmployeeResponse(
                1L,
                "Arun",
                "Kumar",
                "arun@example.com",
                "Engineering",
                "Java Developer",
                BigDecimal.valueOf(50000),
                request.joiningDate(),
                true,
                LocalDateTime.now(),
                LocalDateTime.now()
        );


        when(employeeRepository.findById(1L)).thenReturn(Optional.of(employee));

        when(employeeRepository.save(employee)).thenReturn(employee);

        when(employeeMapper.toEmployeeResponse(employee)).thenReturn(response);

        EmployeeResponse actualResponse  =
                employeeServiceImpl.updateEmployee(employee.getId(),request);

        assertNotNull(actualResponse);
        assertEquals(actualResponse .id(),employee.getId());
        assertEquals("Arun",actualResponse.firstName());
        assertEquals("arun@example.com",actualResponse.email());
    }

    @Test
    void deleteEmployee() {
        Employee employee = Employee.builder()
                .id(1L)
                .firstName("Arun")
                .lastName("Kumar")
                .email("arun@example.com")
                .department("Engineering")
                .designation("Java Developer")
                .salary(BigDecimal.valueOf(50000))
                .joiningDate(LocalDate.now())
                .active(true)
                .build();

        when(employeeRepository.findById(1L)).thenReturn(Optional.of(employee));

        String actualResponse = employeeServiceImpl.deleteEmployee(1L);

        assertEquals("Employee Arun Kumar [id:1] deleted",actualResponse);

        verify(employeeRepository).findById(1L);
        verify(employeeRepository).delete(employee);
    }

    @Test
    void searchByDepartment() {

        Pageable pageable = PageRequest.of(0,10);
        String department = "Engineering";

        Employee employee = Employee.builder()
                .id(1L)
                .firstName("Arun")
                .lastName("Kumar")
                .department("Engineering")
                .build();

        EmployeeResponse response = new EmployeeResponse(
                1L, "Arun", "Kumar", "arun@example.com",
                "Engineering", "Java Developer",
                BigDecimal.valueOf(50000), LocalDate.now(),
                true, LocalDateTime.now(), LocalDateTime.now()
        );

        Page<Employee> employeePage = new PageImpl<>(List.of(employee));

        when(employeeRepository.findByDepartmentIgnoreCase(department,pageable))
                .thenReturn(employeePage);

        when(employeeMapper.toEmployeeResponse(employee))
                .thenReturn(response);

        Page<EmployeeResponse> actualResponse =
                employeeServiceImpl.searchByDepartment(department,pageable);

        assertNotNull(actualResponse);
        assertEquals(1,actualResponse.getTotalElements());
        assertEquals("Engineering",actualResponse.getContent()
                .get(0).department());


        verify(employeeRepository)
                .findByDepartmentIgnoreCase(department,pageable);

        verify(employeeMapper).toEmployeeResponse(employee);
    }

    @Test
    void searchBySalary() {
        Pageable pageable = PageRequest.of(0,10);
        BigDecimal salary = BigDecimal.valueOf(50000);

        Employee employee = Employee.builder()
                .id(1L)
                .firstName("Arun")
                .lastName("Kumar")
                .department("Engineering")
                .build();

        EmployeeResponse response = new EmployeeResponse(
                1L, "Arun", "Kumar", "arun@example.com",
                "Engineering", "Java Developer",
                BigDecimal.valueOf(50000), LocalDate.now(),
                true, LocalDateTime.now(), LocalDateTime.now()
        );

        Page<Employee> page = new PageImpl<>(List.of(employee));

        when(employeeRepository.findBySalaryGreaterThanEqual(salary,pageable))
                .thenReturn(page);

        when(employeeMapper.toEmployeeResponse(employee)).thenReturn(response);

        Page<EmployeeResponse> actualResponse =
                employeeServiceImpl.searchBySalary(salary,pageable);

        assertNotNull(actualResponse);
        assertEquals("Arun",actualResponse.getContent().get(0)
                .firstName());

        verify(employeeRepository).findBySalaryGreaterThanEqual(salary,pageable);
        verify(employeeMapper).toEmployeeResponse(employee);
    }

    @Test
    void searchBySalaryAndDepartment() {
        Pageable pageable = PageRequest.of(0,10);
        String department = "Engineering";
        BigDecimal salary = BigDecimal.valueOf(50000);

        Employee employee = Employee.builder()
                .id(1L)
                .firstName("Arun")
                .lastName("Kumar")
                .department("Engineering")
                .build();

        EmployeeResponse response = new EmployeeResponse(
                1L, "Arun", "Kumar", "arun@example.com",
                "Engineering", "Java Developer",
                BigDecimal.valueOf(50000), LocalDate.now(),
                true, LocalDateTime.now(), LocalDateTime.now()
        );

        Page<Employee> employeePage = new PageImpl<>(List.of(employee));

        when(employeeRepository.findByDepartmentIgnoreCaseAndSalaryGreaterThanEqual(
                department,
                salary,
                pageable)).thenReturn(employeePage);

        when(employeeMapper.toEmployeeResponse(employee)).thenReturn(response);

        Page<EmployeeResponse> actualResponse =
                employeeServiceImpl.searchBySalaryAndDepartment(
                        department,
                        salary,
                        pageable
                );

        assertNotNull(actualResponse);
        assertEquals("Arun",actualResponse.getContent()
                .get(0).firstName());

        verify(employeeRepository)
                .findByDepartmentIgnoreCaseAndSalaryGreaterThanEqual(
                        department,salary,pageable);
        verify(employeeMapper).toEmployeeResponse(employee);
    }
}