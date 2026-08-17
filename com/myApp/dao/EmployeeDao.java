package com.myApp.dao;

import java.util.List;

import com.myApp.model.Employee;

public interface EmployeeDao {
	
	int createEmployee(Employee emp);
	int updateEmployee(int id,float sal,String add);
	int deleteEmployee(int id);
	List<Employee> viewEmployee();
	Employee viewEmployeeById(int id);
}
