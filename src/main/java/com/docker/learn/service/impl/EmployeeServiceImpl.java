package com.docker.learn.service.impl;

import com.docker.learn.dto.EmployeeDto;
import com.docker.learn.entity.Employee;
import com.docker.learn.exception.EmployeeNotFoundException;
import com.docker.learn.mapper.EmployeeMapper;
import com.docker.learn.repository.EmployeeRepository;
import com.docker.learn.service.EmployeeService;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@AllArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {


    private final EmployeeMapper employeeMapper;
    private final EmployeeRepository employeeRepository;

    @Override
    public EmployeeDto getEmployee(String employeeId) {

        log.info("Fetching employee {}", employeeId);

        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() ->
                        new EmployeeNotFoundException("Employee not found"));

        return employeeMapper.toDto(employee);
    }

    @Override
    public void saveEmployee(EmployeeDto employeeDto) {
        log.info("Saving employee to db ${}", employeeDto.getEmployeeName());
        Employee employee = employeeMapper.toEntity(employeeDto);
        employeeRepository.save(employee);
    }

    @Override
    @Transactional
    public void updateEmployee(String employeeId, EmployeeDto employeeDto) {
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee not found"));

        log.info("Fetch employee by id ${}", employee.getEmployeeId());

        employeeMapper.updateEmployeeFromDto(employeeDto, employee);
    }

    @Override
    public List<EmployeeDto> getAllEmployees() {
        List<Employee> employees = employeeRepository.findAll();
        log.info("Fetch all employees ${}", employees.size());
        return employeeMapper.toDtoList(employees);
    }
}
