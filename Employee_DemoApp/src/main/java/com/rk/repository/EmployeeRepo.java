package com.rk.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.rk.entity.Employee;
@Repository
public interface EmployeeRepo extends JpaRepository<Employee, Integer>{

}
