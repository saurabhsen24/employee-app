package com.docker.learn.service;

import com.docker.learn.dto.EmployeeDto;
import com.docker.learn.entity.Employee;

import java.util.List;

public interface EmployeeService {


    EmployeeDto getEmployee(String employeeId);

    void saveEmployee(EmployeeDto employeeDto);

    void updateEmployee(String employeeId, EmployeeDto employeeDto);

    List<EmployeeDto> getAllEmployees();

}
