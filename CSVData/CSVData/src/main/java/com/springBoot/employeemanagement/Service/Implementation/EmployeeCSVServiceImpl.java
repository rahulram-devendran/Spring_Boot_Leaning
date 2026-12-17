package com.springBoot.employeemanagement.Service.Implementation;

import com.opencsv.bean.CsvToBean;
import com.opencsv.bean.CsvToBeanBuilder;
import com.springBoot.employeemanagement.DTO.EmployeeRequestCSV;
import com.springBoot.employeemanagement.Service.EmployeeCSVService;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

@Service
public class EmployeeCSVServiceImpl implements EmployeeCSVService {
    @Override
    public List<EmployeeRequestCSV> convertCSVList(File csvFile) {
        try {
            return new CsvToBeanBuilder<EmployeeRequestCSV>(new FileReader(csvFile))
                    .withType(EmployeeRequestCSV.class)
                    .build().parse();
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
}
