package com.rk.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.rk.dto.Request;
import com.rk.dto.Response;
import com.rk.entity.Employee;
import com.rk.repository.EmployeeRepo;
import com.rk.service.EmployeeService;
import com.rk.util.Status;

@Service
public class EmployeeService implements EmpService {

    @Autowired
    private EmployeeRepo employeeRepository;

    @Override
    public Response addEmployee(Request request) {
        Employee emp = new Employee();
        emp.setEmpFirstName(request.getEmpFirstName());
        emp.setEmpLastName(request.getEmpLastName());
        emp.setEmpEmail(request.getEmpEmail());
        emp.setEmpPhone(request.getEmpPhone());
        emp.setEmpDob(request.getEmpDob());
        emp.setEmpPassword(request.getEmpPassword());

        // ✅ Save to DB
        employeeRepository.save(emp);

        Response response = new Response();
        response.setResponse("Employee added successfully");
        response.setStatus(Status.SUCCESS);
        return response;
    }

    @Override
    public List<Employee> getList() {
        // ✅ Fetch all from DB
        return employeeRepository.findAll();
    }

    @Override
    public Response updateEmployee(int eid, Request request) {
        Response response = new Response();
        return employeeRepository.findById(eid).map(emp -> {
            emp.setEmpFirstName(request.getEmpFirstName());
            emp.setEmpLastName(request.getEmpLastName());
            emp.setEmpEmail(request.getEmpEmail());
            emp.setEmpPhone(request.getEmpPhone());
            emp.setEmpDob(request.getEmpDob());
            emp.setEmpPassword(request.getEmpPassword());

            employeeRepository.save(emp);  // ✅ Update in DB
            response.setResponse("Employee updated successfully");
            response.setStatus(Status.SUCCESS);
            return response;
        }).orElseGet(() -> {
            response.setResponse("Employee not found");
            response.setStatus(Status.FAIL);
            return response;
        });
    }

    @Override
    public String removeEmployee(int eid) {
        if (employeeRepository.existsById(eid)) {
            employeeRepository.deleteById(eid); // ✅ Remove from DB
            return "Employee removed successfully";
        }
        return "Employee not found";
    }

    @Override
	public Long getEmpCount() {
		// TODO Auto-generated method stub
		
		long count = employeeRepository.count();
		System.out.println(count);
		return count;
	}
    

}
