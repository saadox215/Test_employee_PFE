package org.example.ex.Controller;

import lombok.RequiredArgsConstructor;
import org.example.ex.DTO.EmployeeResponse;
import org.example.ex.Service.EmployeeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/employee")
@CrossOrigin("http://localhost:3000")
public class EmployeeController {
    private final EmployeeService employeeService;

    @GetMapping
    public ResponseEntity<List<EmployeeResponse>> getEmployees(){
        return ResponseEntity.ok(employeeService.getAllEmployees());
    }
}
