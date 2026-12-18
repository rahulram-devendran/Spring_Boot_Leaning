package com.springBoot.employeemanagement.Service.Implementation;

import com.springBoot.employeemanagement.DTO.EmployeeRequestCSV;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.util.ResourceUtils;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class EmployeeCSVServiceImplTest {

//    EmployeeCSVServiceImpl employeeCSVService = new EmployeeCSVServiceImpl();
//
//    @Test
//    void convertCSVtoData() throws IOException {
//        File file = ResourceUtils.getFile("classpath:csvdata/EmplCSVData.csv");
//
//        MockMultipartFile mockMultipartFile =
//                new MockMultipartFile("file",file.getName(),
//                        "text/csv",new FileInputStream(file));
//
//        List<EmployeeRequestCSV> employeeRequestCSVList
//                = employeeCSVService.convertCSVList(mockMultipartFile);
//
//        System.out.println(employeeRequestCSVList.size());

}