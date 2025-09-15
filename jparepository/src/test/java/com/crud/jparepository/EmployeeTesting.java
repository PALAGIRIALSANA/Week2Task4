package com.crud.jparepository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;


import com.crud.jparepository.controller.EmployeeController;
import com.crud.jparepository.entity.Employee;
import com.crud.jparepository.exception.EmployNotFoundException;

import jakarta.validation.ValidationException;

@SpringBootTest
class EmployeeTesting {

	@Autowired
	private EmployeeController controller;
	Employee emp;
    @Test
    void testValidEmployee() {
        emp = new Employee(null, "alsanar", "CSE");
        assertEquals("data is successfully added to the database", controller.create(emp).getBody());
    }
    @Test
    void testMissingDepartment() {
        emp = new Employee(null, "abc", null);
        ValidationException ex = assertThrows(ValidationException.class, () -> controller.create(emp));
        assertEquals("Department is required", ex.getMessage());
    }
    @Test
    void testMissingName() {
        emp = new Employee(null, null,"cse");
        ValidationException ex = assertThrows(ValidationException.class, () -> controller.create(emp));
        assertEquals("Name is required", ex.getMessage());
    }
    @Test
    void testEmployeeNotFound() {
        emp = new Employee(100L, "superrr", "sss");
        EmployNotFoundException ex = assertThrows(EmployNotFoundException.class, () -> controller.getById(200L));
        assertEquals("Employee not found 200", ex.getMessage());
    }
    
    @Test
    void testEmployeeNotFound1() {
         emp = new Employee(100L, "als", "sss");
        EmployNotFoundException ex = assertThrows(EmployNotFoundException.class, () -> controller.delete(200L));
        assertEquals("Employee not found 200", ex.getMessage());
    }
    
    @Test
    void testInvalidNameFormat() {
        emp = new Employee(null, "12345", "CSE");
        ValidationException ex = assertThrows(ValidationException.class, () -> controller.create(emp));
        assertEquals("Name must be 3 to 50 alphabetic characters", ex.getMessage());
    }


}
