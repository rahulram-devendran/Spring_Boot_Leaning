package com.springBoot.employeemanagement.Service.Implementation;

import com.springBoot.employeemanagement.DTO.EmployeeRequestCSV;
import com.springBoot.employeemanagement.Mapper.EmployeeMapper;
import com.springBoot.employeemanagement.Repository.EmployeeRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.util.ResourceUtils;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class EmployeeCSVServiceImplTest {
    @Mock
    private EmployeeRepository employeeRepository;

    @Mock
    private EmployeeMapper employeeMapper;

    @InjectMocks
    EmployeeCSVServiceImpl employeeCSVService;

    @Test
    void convertCSVtoData() throws IOException {
        File file = ResourceUtils.getFile("classpath:csvdata/EmplCSVData.csv");

        MockMultipartFile mockMultipartFile =
                new MockMultipartFile("file",file.getName(),
                        "text/csv",new FileInputStream(file));

        List<EmployeeRequestCSV> employeeRequestCSVList
                = employeeCSVService.convertCSVList(mockMultipartFile);

        assertNotNull(employeeRequestCSVList);
        assertEquals(employeeRequestCSVList.size(), 10);

}
}