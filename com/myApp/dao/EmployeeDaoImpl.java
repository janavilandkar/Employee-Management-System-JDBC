package com.myApp.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.myApp.model.Employee;
import com.myApp.util.CreateConnection;

public class EmployeeDaoImpl implements EmployeeDao{

	Connection con=CreateConnection.initConnection();
	
	@Override
	public int createEmployee(Employee emp) {
		int x=0;
		try 
		{
			PreparedStatement ps=con.prepareStatement("insert into employee_db values(?,?,?,?)");
			ps.setInt(1, emp.getId());
			ps.setString(2, emp.getName());
			ps.setString(3, emp.getAddress());
			ps.setFloat(4, emp.getSalary());
			
			x=ps.executeUpdate();
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
		return x;
	}

	@Override
	public int updateEmployee(int id, float sal, String add) {
		int x=0;
		try 
		{
			PreparedStatement ps=con.prepareStatement("update employee_db set salary=?, location=? where id=?");
			ps.setFloat(1, sal);
			ps.setString(2, add);
			ps.setInt(3, id);
			
			x=ps.executeUpdate();
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
		return x;
	}

	@Override
	public int deleteEmployee(int id) {
		int x=0;
		try 
		{
			PreparedStatement ps=con.prepareStatement("delete from employee_db where id=?");
			ps.setInt(1, id);
			x=ps.executeUpdate();
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
		return x;
	}

	@Override
	public List<Employee> viewEmployee() {
		List<Employee> list = new ArrayList<Employee>();
		try 
		{
			PreparedStatement ps=con.prepareStatement("select * from employee_db");
			ResultSet rs=ps.executeQuery();
			while(rs.next())
			{
				Employee e1=new Employee();
				int i=rs.getInt(1);
				e1.setId(i);
				// or we can write like this
				e1.setName(rs.getString(2));
				e1.setAddress(rs.getString(3));
				e1.setSalary(rs.getFloat(4));
				
				list.add(e1);
			}
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public Employee viewEmployeeById(int id) {
		Employee e1=new Employee();
		try 
		{
			PreparedStatement ps=con.prepareStatement("select * from employee_db where id=?");
			ps.setInt(1, id);
			ResultSet rs=ps.executeQuery();
			while(rs.next())
			{
				e1.setId(rs.getInt(1));
				e1.setName(rs.getString(2));
				e1.setAddress(rs.getString(3));
				e1.setSalary(rs.getFloat(4));
			}
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
		return e1;
	}

}
