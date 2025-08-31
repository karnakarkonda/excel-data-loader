package com.example.ExcelDataLoader.repo;

import com.example.ExcelDataLoader.bean.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepo extends JpaRepository<Employee,Integer> {

}
