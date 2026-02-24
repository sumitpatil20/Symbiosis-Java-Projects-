package com.app;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class EmployeeManagementSystemDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
    // how many male and female in organization    //:: = method reference
		List<Employee> al = EmployeeList.getList();
		Map<String,Long> employeeGenderCount = al.stream().collect(Collectors.groupingBy(Employee::getEmpGender,Collectors.counting()));
		System.out.println(employeeGenderCount);
	// how may department 
		Map<String,Long> employeeDeptCount = al.stream().collect(Collectors.groupingBy(Employee::getEmpDept,Collectors.counting()));
		System.out.println(employeeDeptCount);
	// print all department
		al.stream().map(Employee::getEmpDept).distinct().forEach(System.out::println);
	// Number of Department in organization
		long a = al.stream().map(Employee::getEmpDept).distinct().count();
		System.out.println(a);
	// What is average age of male and female
		Map<String, Double> employeeAvgAge= al.stream().collect(Collectors.groupingBy(Employee::getEmpGender,Collectors.averagingInt(Employee:: getEmpAge)));
		System.out.println(employeeAvgAge);
	//get details of high payment employee
		Optional<Employee> highPayEmp = al.stream().collect(Collectors.maxBy(Comparator.comparingDouble(Employee :: getEmpSalary)));
		System.out.println(highPayEmp);
	//get details of low payment employee
		Optional<Employee> minPayEmp = al.stream().collect(Collectors.minBy(Comparator.comparingDouble(Employee :: getEmpSalary)));
		System.out.println(minPayEmp);
	// get details of employee having highest payment in a department 
	// print employee names who have joined after 2020
		System.out.println("Employee joined after 2020");
		al.stream().filter(e -> e.getEmpYearOfJoining() >= 2020).map(Employee :: getEmpName).forEach(System.out::println);
	// print employee names who have joined before 2020
		System.out.println("Employee joined before 2020");
		al.stream().filter(e -> e.getEmpYearOfJoining() <= 2020).map(Employee :: getEmpName).forEach(System.out::println);
	// print employee names who have joined in 2020
		System.out.println("Employee joined in 2023");
		al.stream().filter(e -> e.getEmpYearOfJoining() == 2023).map(Employee :: getEmpName).forEach(System.out::println);
		
	// Average salary of each department
		Map<String, Double> employeeAvgSal= al.stream().collect(Collectors.groupingBy(Employee::getEmpDept,Collectors.averagingInt(Employee:: getEmpSalary)));
		System.out.println(employeeAvgSal);


	}

}
