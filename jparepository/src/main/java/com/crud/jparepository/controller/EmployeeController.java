package com.crud.jparepository.controller;



import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.crud.jparepository.entity.Employee;
import com.crud.jparepository.service.EmployeeService;
import com.crud.jparepository.service.EmployeeValidator;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService service;
    private final EmployeeValidator validator; 
    public EmployeeController(EmployeeService service,EmployeeValidator validator) {
        this.service = service;
        this.validator=validator;
    }

    @PostMapping
    public ResponseEntity<String> create(@RequestBody Employee employee) {
    	
    	validator.validate(employee);
        return new ResponseEntity<>(service.save(employee),HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Employee>> getAll() {
        return new ResponseEntity<>(service.getAll(),HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Employee> getById(@PathVariable Long id) {
        return new ResponseEntity<>(service.getById(id),HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> update(@PathVariable Long id,@RequestBody Employee employee) {
    	validator.validate(employee);
        return  new ResponseEntity<>(service.update(id, employee),HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        return  new ResponseEntity<>(service.delete(id),HttpStatus.OK);
    }
}