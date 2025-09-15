package com.crud.jparepository.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.crud.jparepository.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
	
	
}