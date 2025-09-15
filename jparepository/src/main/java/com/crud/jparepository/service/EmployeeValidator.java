package com.crud.jparepository.service;

import jakarta.annotation.PostConstruct;
import jakarta.validation.ValidationException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.crud.jparepository.entity.Employee;

import java.util.regex.Pattern;

@Component
public class EmployeeValidator {

    @Value("${employee.name.required}")
    private String nameRequiredMessage;

    @Value("${employee.name.min}")
    private int nameMin;

    @Value("${employee.name.max}")
    private int nameMax;

    @Value("${employee.name.regex}")
    private String nameRegex;

    @Value("${employee.name.message}")
    private String nameValidationMessage;

    @Value("${employee.department.required}")
    private String deptRequiredMessage;

    @Value("${employee.department.min}")
    private int deptMin;

    @Value("${employee.department.max}")
    private int deptMax;

    @Value("${employee.department.message}")
    private String deptValidationMessage;

    private Pattern namePattern;

    @PostConstruct
    public void init() {
        namePattern = Pattern.compile(nameRegex);
    }

    public void validate(Employee emp) {
        if (emp.getName() == null || emp.getName().trim().isEmpty()) {
            throw new ValidationException(nameRequiredMessage);
        }
        if (emp.getName().length() < nameMin || emp.getName().length() > nameMax || !namePattern.matcher(emp.getName()).matches()) {
            throw new ValidationException(nameValidationMessage);
        }

        if (emp.getDepartment() == null || emp.getDepartment().trim().isEmpty()) {
            throw new ValidationException(deptRequiredMessage);
        }
        if (emp.getDepartment().length() < deptMin || emp.getDepartment().length() > deptMax) {
            throw new ValidationException(deptValidationMessage);
        }
    }
}