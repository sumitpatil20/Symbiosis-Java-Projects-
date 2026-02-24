// com/rk/service/EmployeeService.java
package com.rk.service;

import java.util.List;
import com.rk.dto.Request;
import com.rk.dto.Response;
import com.rk.entity.Employee;

public interface EmpService {
    Response addEmployee(Request request);
    List<Employee> getList();
    Response updateEmployee(int eid, Request request);
    String removeEmployee(int eid);
	Long getEmpCount();
}
