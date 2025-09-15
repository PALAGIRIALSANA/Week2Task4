package com.crud.jparepository.service;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Service;

import com.crud.jparepository.entity.Employee;
import com.crud.jparepository.exception.EmployNotFoundException;
import com.crud.jparepository.repository.EmployeeRepository;

import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository repo;
    private static final Logger log = LogManager.getLogger(EmployeeService.class);

    public EmployeeService(EmployeeRepository repo) {
        this.repo = repo;
    }

    public String save(Employee employee) {
        try {
            log.debug("Saving employee: {}", employee.getName());
            repo.save(employee);
            return "Data is successfully added to the database";
        } catch (Exception e) {
            log.error("Error while saving employee: {}", e.getMessage());
            throw new RuntimeException("Unable to save employee due to internal error");
        }
    }

    public List<Employee> getAll() {
        try {
            return repo.findAll();
        } catch (Exception e) {
            log.error("Error while fetching all employees: {}", e.getMessage());
            throw new RuntimeException("Unable to fetch employees due to internal error");
        }
    }

    public Employee getById(Long id) {
        try {
            Employee employee = repo.findById(id).orElse(null);
            if (employee == null)
                throw new EmployNotFoundException("Employee not found " + id);
            return employee;
        } catch (EmployNotFoundException enfe) {
            log.warn(enfe.getMessage());
            throw enfe;
        } catch (Exception e) {
            log.error("Error while fetching employee by ID {}: {}", id, e.getMessage());
            throw new RuntimeException("Unable to fetch employee due to internal error");
        }
    }

    public String update(Long id, Employee updated) {
        try {
            Employee emp = getById(id);
            emp.setName(updated.getName());
            emp.setDepartment(updated.getDepartment());
            repo.save(emp);
            return "Employee is successfully updated";
        } catch (Exception e) {
            log.error("Error while updating employee: {}", e.getMessage());
            throw new RuntimeException("Unable to update employee due to internal error");
        }
    }

    public String delete(Long id) {
        try {
            Employee emp = getById(id);
            repo.delete(emp);
            return "Employee is successfully deleted";
        } catch (Exception e) {
            log.error("Error while deleting employee: {}", e.getMessage());
            throw new RuntimeException("Unable to delete employee due to internal error");
        }
    }
}
