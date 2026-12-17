package com.springBoot.employeemanagement.Service.Implementation;

import com.springBoot.employeemanagement.DTO.EmployeeRequestCSV;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.ResourceUtils;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class EmployeeCSVServiceImplTest {

    EmployeeCSVServiceImpl employeeCSVService = new EmployeeCSVServiceImpl();

    @Test
    void convertCSVtoData() throws FileNotFoundException {
        File file = ResourceUtils.getFile("classpath:csvdata/EmplCSVData.csv");

        List<EmployeeRequestCSV> employeeRequestCSVList =
                employeeCSVService.convertCSVList(file);

        System.out.println(employeeRequestCSVList.size());

    }
}