package com.docker.learn.exception;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public class EmployeeNotFoundException extends RuntimeException {

    private final String message;

}
