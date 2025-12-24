package org.example.ex.Service;

import org.example.ex.DTO.EmployeeResponse;

import java.util.List;

public interface EmployeeService {
    List<EmployeeResponse> getAllEmployees();
}
