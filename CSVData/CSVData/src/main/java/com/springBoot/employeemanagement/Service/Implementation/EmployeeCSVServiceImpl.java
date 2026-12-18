package com.springBoot.employeemanagement.Service.Implementation;

import com.opencsv.bean.CsvToBean;
import com.opencsv.bean.CsvToBeanBuilder;
import com.springBoot.employeemanagement.DTO.EmployeeRequestCSV;
import com.springBoot.employeemanagement.Mapper.EmployeeMapper;
import com.springBoot.employeemanagement.Repository.EmployeeRepository;
import com.springBoot.employeemanagement.Service.EmployeeCSVService;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

@Service
public class EmployeeCSVServiceImpl implements EmployeeCSVService {
    private final EmployeeRepository employeeRepository;
    private final EmployeeMapper employeeMapper;

    public EmployeeCSVServiceImpl(EmployeeRepository employeeRepository, EmployeeMapper employeeMapper) {
        this.employeeRepository = employeeRepository;
        this.employeeMapper = employeeMapper;
    }

    @Override
    public List<EmployeeRequestCSV> convertCSVList(MultipartFile csvFile) {
        
        validateCSVFile(csvFile);
        
        try(var reader = new InputStreamReader(
                csvFile.getInputStream(),StandardCharsets.UTF_8)
        ) {
            List<EmployeeRequestCSV> employeeRequestCSVList =  new CsvToBeanBuilder<EmployeeRequestCSV>(reader)
                    .withType(EmployeeRequestCSV.class)
                    .build().parse();

            employeeRepository.saveAll(employeeRequestCSVList.stream()
                    .map(employeeMapper::toEmployee).toList());

            return employeeRequestCSVList;
        } catch (IOException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    private void validateCSVFile(MultipartFile csvFile) {
        if(csvFile == null || csvFile.isEmpty()) {
            throw new IllegalArgumentException("File Cannot Be Empty");
        }

        String fileName = csvFile.getOriginalFilename();
        if (fileName == null ||
        !fileName.toLowerCase().endsWith(".csv")) {
            throw new IllegalArgumentException("CSV Files are Only Supported");
        }

        String contentType = csvFile.getContentType();

        if (contentType != null &&
        !contentType.equalsIgnoreCase("text/csv") &&
        !contentType.equalsIgnoreCase("application/vnd.ms-excel")) {
            throw new IllegalArgumentException("Unsupported File Format");
        }
    }
}
