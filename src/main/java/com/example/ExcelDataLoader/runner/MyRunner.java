package com.example.ExcelDataLoader.runner;

import com.example.ExcelDataLoader.bean.Employee;
import com.example.ExcelDataLoader.repo.StudentRepo;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.io.File;
import java.util.List;

@Component
public class MyRunner implements CommandLineRunner {
     @Autowired
     private StudentRepo studentRepo;

    @Override
    public void run(String... args) throws Exception {
        System.out.println("hey this is from runner class");
        File file=new File("C:/Users/karnakar/Desktop/Student.xlsx");
        Workbook workbook= new XSSFWorkbook(file);
        Sheet sheet= workbook.getSheetAt(0);
        int rowIndex=0;
        for (Row row : sheet) {
            if (rowIndex == 0) {
                rowIndex++; // Skip the first row
                continue;
            }
            Employee employee=new Employee();
            employee.setEno((int)row.getCell(0).getNumericCellValue());
            employee.setEname(row.getCell(1).getStringCellValue());
            employee.setEsal((float)row.getCell(2).getNumericCellValue());
            employee.setEaddr(row.getCell(3).getStringCellValue());
            studentRepo.save(employee);
            System.out.println("inserted succcessfully");
        }

    }
}
