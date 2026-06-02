package com.example.it211_session16_bai1.controller;

import com.example.it211_session16_bai1.model.Employee;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
public class EmployeeController {
    @GetMapping("/api/v1/employees")
    public List<Employee> getEmployees() {
        return List.of(
                new Employee(1L, "Nguyen Cong Hung", 5000.0),
                new Employee(2L, "Pham Tuan Binh", 6000.0),
                new Employee(3L, "Nguyen Van A", 7000.0)
        );
    }
}