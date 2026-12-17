package com.springBoot.employeemanagement.Controller;

import com.springBoot.employeemanagement.DTO.EmployeeRequest;
import com.springBoot.employeemanagement.DTO.EmployeeResponse;
import com.springBoot.employeemanagement.Entity.Employee;
import com.springBoot.employeemanagement.Exception.EmployeeNotFoundException;
import com.springBoot.employeemanagement.Service.EmployeeService;
import com.sun.jdi.event.ExceptionEvent;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.is;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.mockito.BDDMockito.then;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.assertj.core.api.Assertions.*;

@WebMvcTest(EmployeeController.class)
class EmployeeControllerTest {

    @Autowired
    MockMvc mockMvc;

    @Autowired
    ObjectMapper objectMapper;

    @MockitoBean
    EmployeeService employeeService;

    @BeforeEach
    void setUp() {
    }

    @Test
    void getEmployeeById() throws Exception {
        EmployeeResponse response = new EmployeeResponse(
                1L,
                "Rahul",
                "Devendran",
                "rahul@gmail.com",
                "IT",
                "Software Engineer",
                new BigDecimal("35000.00"),
                LocalDate.of(2025, 2, 1),
                true,
                LocalDateTime.now(),
                LocalDateTime.now()
        );

        given(employeeService.getEmployeeById(any(Long.class)))
                .willReturn(response);

        mockMvc.perform(get("/api/employee/{id}", response.id())
                        .contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id", is(response.id().intValue())))
                .andExpect(jsonPath("$.firstName", is(response.firstName().toString())))
                .andDo(print());
    }

    @Test
    void getAllEmployees() throws Exception {
        EmployeeResponse response = new EmployeeResponse(
                1L,
                "Rahul",
                "Devendran",
                "rahul@gmail.com",
                "IT",
                "Software Engineer",
                new BigDecimal("35000.00"),
                LocalDate.of(2025, 2, 1),
                true,
                LocalDateTime.now(),
                LocalDateTime.now()
        );

        Page<EmployeeResponse> pageres = new PageImpl<>(List.of(response));

        given(employeeService.getAllEmployees(any(Pageable.class))).willReturn(pageres);

        mockMvc.perform(get("/api/employee")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.content[0].firstName", is(response.firstName())))
                .andDo(print());

    }

    @Test
    void testCreateNewEmployee() throws Exception {

        EmployeeRequest request = new EmployeeRequest(
                "Arun",
                "Kumar",
                "arun.kumar@gmail.com",
                "Finance",
                "Financial Analyst",
                new BigDecimal("45000.00"),
                LocalDate.of(2024, 8, 15),
                true
        );


        EmployeeResponse response = new EmployeeResponse(
                1L,
                "Arun",
                "Kumar",
                "arun.kumar@gmail.com",
                "Finance",
                "Financial Analyst",
                new BigDecimal("45000.00"),
                LocalDate.of(2024, 8, 15),
                true,
                LocalDateTime.now(),
                LocalDateTime.now()
        );

        given(employeeService.createEmployee(any(EmployeeRequest.class)))
                .willReturn(response);



        mockMvc.perform(post("/api/employee")
                        .accept(MediaType.APPLICATION_JSON)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id",is(response.id().intValue())))
                .andDo(print());
    }

    @Test
    void testUpdateEmployee() throws Exception {
        EmployeeRequest request = new EmployeeRequest(
                "Arun",
                "Kumar",
                "arun.kumar@gmail.com",
                "Finance",
                "Financial Analyst",
                new BigDecimal("45000.00"),
                LocalDate.of(2024, 8, 15),
                true
        );

        EmployeeResponse response = new EmployeeResponse(
                1L,
                "Arun",
                "Kumar",
                "arun.kumar@gmail.com",
                "Finance",
                "Financial Analyst",
                new BigDecimal("45000.00"),
                LocalDate.of(2024, 8, 15),
                true,
                LocalDateTime.now(),
                LocalDateTime.now()
        );

        given(employeeService.updateEmployee(response.id(),request))
                .willReturn(response);

        mockMvc.perform(put("/api/employee/{id}",response.id())
                        .contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id",is(response.id().intValue())))
                .andDo(print());

        then(employeeService).should()
                .updateEmployee(any(Long.class),any(EmployeeRequest.class));
    }

    @Test
    void testDeleteEmployee() throws Exception {
        Long id = 1L;

        given(employeeService.deleteEmployee(id))
                .willReturn("Employee Arun Kumar [id:1] deleted");

        ArgumentCaptor<Long> captor = ArgumentCaptor.forClass(Long.class);

        mockMvc.perform(delete("/api/employee/{id}",id))
                .andExpect(status().isOk())
                .andExpect(content().string(
                        "Employee Arun Kumar [id:1] deleted"
                ))
                .andDo(print());

        then(employeeService).should().deleteEmployee(captor.capture());

        assertThat(captor.getValue()).isEqualTo(1L);
    }

    @Test
    void testGetEmployeeNotFound() throws Exception {

        given(employeeService.getEmployeeById(any(Long.class)))
                .willThrow(EmployeeNotFoundException.class);

        mockMvc.perform(get("/api/employee/{id}",1L))
                .andExpect(status().isNotFound())
                .andDo(print());
    }
}