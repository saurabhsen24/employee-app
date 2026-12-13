package com.docker.learn.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class EmployeeDto {

    private String employeeId;
    private String employeeName;
    private String employeeCode;

}
