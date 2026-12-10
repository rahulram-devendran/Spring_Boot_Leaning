package com.springBoot.employeemanagement.Controller;

import com.springBoot.employeemanagement.DTO.EmployeeResponse;
import com.springBoot.employeemanagement.Service.EmployeeService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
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

import static org.hamcrest.Matchers.is;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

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
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id", is(response.id().intValue())))
                .andExpect(jsonPath("$.firstName", is(response.firstName())))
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
                .andExpect(jsonPath("$.content[*].firstName", is(response.firstName())))
                .andDo(print());

    }

    @Test
    void testCreateNewEmployee(){
        //ObjectMapper objectMapper = new ObjectMapper();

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

        System.out.println(objectMapper.writerWithDefaultPrettyPrinter()
                .writeValueAsString(response));

    }
}