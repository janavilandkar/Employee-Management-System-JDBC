package com.myApp;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

import com.myApp.dao.EmployeeDao;
import com.myApp.dao.EmployeeDaoImpl;
import com.myApp.model.Employee;
import com.myApp.util.CreateConnection;

public class EmpApp {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		do {
			System.out.println();
			System.out.println("===== Employee Management System =====");
			System.out.println("1. Add Employee");
			System.out.println("2. Update Employee");
			System.out.println("3. Delete Employee");
			System.out.println("4. View All Employees");
			System.out.println("5. Search Employee by id");
			System.out.println("6. Exit");
			
			System.out.print("Enter your choice: ");
			int ch=sc.nextInt();
			
			EmployeeDao ed= new EmployeeDaoImpl();
			
			switch(ch)
			{
				case 1:
					System.out.print("Enter id, name, Location, salary ");
					Employee e=new Employee(sc.nextInt(), sc.next(), sc.next(), sc.nextFloat());
					int res=ed.createEmployee(e);
					if(res>0)
					{
						System.out.println("Employee added");
					}
					else {
						System.err.println("Error in employee creation");
					}
				break;
				
				case 2:
					System.out.print("Enter id and updated salary, address ");
					res=ed.updateEmployee(sc.nextInt(), sc.nextFloat(), sc.next());
					if(res>0)
					{
						System.out.println("Employee Updated");
					}
					else {
						System.err.println("Error in employee updation");
					}
				break;
					
				case 3:
					System.out.print("Enter id: ");
					res=ed.deleteEmployee(sc.nextInt());
					if(res>0)
					{
						System.out.println("Employee deleted");
					}
					else {
						System.err.println("Error in employee deletion");
					}
				break;
				
				case 4:
					List<Employee> listemp= ed.viewEmployee();
					for(Employee e1: listemp)
					{
						System.out.println(e1);
					}
				break;
				
				case 5:
					System.out.print("Enter id: ");
					Employee e2=ed.viewEmployeeById(sc.nextInt());
					System.out.println(e2);
				break;
				
				case 6:
					try 
					{
						CreateConnection.initConnection().close();
					} 
					catch (SQLException ex) 
					{
						ex.printStackTrace();
					}
					System.exit(0);
				break;
				
				default:
					System.out.println("Invalid choice");
			}
		}while(true);
	}

}
