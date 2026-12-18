package com.springBoot.employeemanagement.Service;

import com.springBoot.employeemanagement.DTO.EmployeeRequestCSV;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.util.List;

public interface EmployeeCSVService {
    List<EmployeeRequestCSV> convertCSVList(MultipartFile csvFile);
}
