package com.springBoot.employeemanagement.Repository;

import com.springBoot.employeemanagement.Entity.Employee;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.DynamicPropertyRegistrar;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.postgresql.PostgreSQLContainer;
import javax.sql.DataSource;
import java.rmi.registry.Registry;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Testcontainers
//@ActiveProfiles("dev")
public class PostGreContainerTest {

    @Container
    @ServiceConnection
    static PostgreSQLContainer postgres =
            new PostgreSQLContainer("postgres:17-alpine");

//    @DynamicPropertySource
//    static void postgreContainerSetup(DynamicPropertyRegistry registry){
//                registry.add("spring.datasource.url",
//                        postgres::getJdbcUrl);
//                registry.add("spring.datasource.username",
//                        postgres::getUsername);
//                registry.add("spring.datasource.password",
//                        postgres::getPassword);
//    }

    @Autowired
    DataSource dataSource;

    @Autowired
    EmployeeRepository employeeRepository;

    @Test
    void testListEmployee(){
        List<Employee> employeeList = employeeRepository.findAll();

        assertEquals(employeeList.size(),0);
    }
}
