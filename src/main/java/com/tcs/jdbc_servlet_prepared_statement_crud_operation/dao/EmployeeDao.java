package com.tcs.jdbc_servlet_prepared_statement_crud_operation.dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.tcs.jdbc_servlet_prepared_statement_crud_operation.connection.JdbcEmployeeConnection;
import com.tcs.jdbc_servlet_prepared_statement_crud_operation.dto.Employee;


public class EmployeeDao {
	
	Connection connection = JdbcEmployeeConnection.createJdbcEmployeeConnection();
	private final String insertEmployeeQuery = "insert into employee (id,name,email,password,phone,dob,doj) value(?,?,?,?,?,?,?)";

	
	/**
	 * saveEmployeeDao(Employee employee) method
	 * @return Employee
	 * 
	 */
	
	public Employee saveEmployeeDao(Employee employee)
	{
		int id = employee.getId();
		String name = employee.getName();
		String email = employee.getEmail();
		String pass = employee.getPassword();
		Long phone = employee.getPhone();
		LocalDate dob = employee.getDob();
		LocalDate doj = employee.getDoj();

		
		
		try {
			PreparedStatement ps = connection.prepareStatement(insertEmployeeQuery);
			ps.setInt(1, id);
			ps.setString(2, name);
			ps.setString(3, email);
			ps.setString(4, pass);
			ps.setLong(5, phone);
			ps.setObject(6, dob);
			ps.setObject(7, doj);
			
			int a = ps.executeUpdate();
			
			return a!=0?employee:null;
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return employee;

		}
		
	}
	/**
	 * 
	 * @param employeeId
	 * @return boolean
	 */
	
	public boolean deleteEmployeByIdDao(int employeeId)
	{
		String deleteEmployeeIdQuery = "delete from employee where id=?";
		
		try {
			PreparedStatement ps = connection.prepareStatement(deleteEmployeeIdQuery);
			
			ps.setInt(1, employeeId);
			
			int a = ps.executeUpdate();
			
			return a!=0?true:false;
			
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}
	}
	
	
	/**
	 * 
	 * @param name
	 * @param empId
	 * @return boolean
	 */
	public boolean updateEmployeeNameByEmployeeIdDao(String name,int employeeid)
	{
		String updateEmployeeNameByEmployeeIdQuery = "update employee set name=? where id=?";
		
		try {
			 PreparedStatement ps = connection.prepareStatement(updateEmployeeNameByEmployeeIdQuery);
			 
			 ps.setString(1, name);
			 ps.setInt(2, employeeid);
			 
			 //int a = ps.executeUpdate();
			 
			 return ps.executeUpdate()!=0?true:false;
			 
			 
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}
	}
	
	/**
	 * @return Employee
	 * @param employeeId
	 * 
	 */
	
	public Employee getEmployeeByIdDao(int id)
	{
		String getEmployeeByIdQuery = "select * from employee where id=?";
		try {
			
              PreparedStatement ps = connection.prepareStatement(getEmployeeByIdQuery);
			
			  ps.setInt(1, id);
			
			
			  ResultSet rs = ps.executeQuery();
			  
			Employee emp = new Employee();

			
			  if(rs.next())
			  {
				int id1 = rs.getInt("id");
				String name = rs.getString("name");
				String email = rs.getString("email");
				String password = rs.getString("password");
				long phone = rs.getLong("phone");
				
				LocalDate dob = rs.getDate("dob").toLocalDate();
				LocalDate doj = rs.getDate("doj").toLocalDate();
				
				emp.setId(id1);
				emp.setName(name);
				emp.setEmail(email);
				emp.setPassword(password);
				emp.setPhone(phone);
				emp.setDob(dob);
				emp.setDoj(doj);
			}	
			return emp;

		  }
		  catch(Exception e)
		  {
			e.printStackTrace();
			return null;

		}
		
	}
	
	    public Employee getEmployeebyNameDao(String empName)
	    {
		
		  String  getStudentQuery = "select * from employee where name = ? ";
		
		 try {
			PreparedStatement ps = connection.prepareStatement(getStudentQuery);
			
			ps.setString(1, empName);
			
			ResultSet rs = ps.executeQuery();
						
			Employee employee = new Employee();

			 while(rs.next())
			 {
				int id = rs.getInt("id");
				String name = rs.getString("name");
				String email = rs.getString("email");
				String password = rs.getString("password");
				long phone = rs.getLong("phone");
				LocalDate dob = rs.getDate("dob").toLocalDate();
				LocalDate doj = rs.getDate("doj").toLocalDate();
	
				employee.setId(id);
				employee.setName(name);
				employee.setEmail(email);
				employee.setPassword(password);
				employee.setPhone(phone);
				employee.setDob(dob);
				employee.setDoj(doj);					
			}
	       	return employee;
	       	
			
		   } catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return null;

		}
		
  }
	    
	    public List<Employee> getAllEmployeeDao()
	    {
	    	
	    	String displayAllEMployeeQuery = "select * from employee";
	    	
	    	try {
				PreparedStatement ps = connection.prepareStatement(displayAllEMployeeQuery);
				ResultSet rs = ps.executeQuery();
				
				List<Employee> employees = new ArrayList<>();
				
				while(rs.next())
				{
					int id = rs.getInt("id");
					String name = rs.getString("name");
					String email = rs.getString("email");
					String password = rs.getString("password");
					long phone = rs.getLong("phone");
					LocalDate dob = rs.getDate("dob").toLocalDate();
					LocalDate doj = rs.getDate("doj").toLocalDate();
					
					Employee employee = new Employee();
					
					employee.setId(id);
					employee.setName(name);
					employee.setEmail(email);
					employee.setPassword(password);
					employee.setPhone(phone);
					employee.setDob(dob);
					employee.setDoj(doj);
					
					employees.add(employee);
				}
				
				return employees;
				
				
			} catch (SQLException e) {
				e.printStackTrace();
				return null;
			}
	    	
	   }
	    
	    /**
	     * @return
	     * @param employees
	     */
	      public void saveMultipleEmployeeDao(List<Employee> employees)
	      {
	    	try {
	    		connection.setAutoCommit(false);
				PreparedStatement ps=connection.prepareStatement(insertEmployeeQuery);
				
				for (Employee employee : employees) {
					
					ps.setInt(1, employee.getId());
					ps.setString(2, employee.getName());
					ps.setString(3, employee.getEmail());
					ps.setString(4, employee.getPassword());
					ps.setLong(5, employee.getPhone());
					ps.setObject(6, employee.getDob());
					ps.setObject(7, employee.getDoj());
					
					ps.addBatch();
							
				}
				
				int a[]=ps.executeBatch();
				connection.commit();
				System.out.println(a.length);
				
			} catch (SQLException e) {
				
				e.printStackTrace();
				
			}
	    	
	    }
	      
	      
	      /**
	       * @return
	       * @param employeeEmail
	       */
	        
	      public Employee getEmployeeByEmailDao(String employeeEmail)
	      {
	    	  
	    	  try {
				CallableStatement cs = connection.prepareCall("call getEmployeeEmail(?)");
				
				cs.setString(1, employeeEmail);
				
				ResultSet rs=cs.executeQuery();
				
				if(rs.next())
				{
					int id = rs.getInt("id");
					String name = rs.getString("name");
					String email = rs.getString("email");
					String password = rs.getString("password");
					long phone = rs.getLong("phone");
					
					LocalDate dob= rs.getDate("dob").toLocalDate();
					LocalDate doj = rs.getDate("doj").toLocalDate();
					
					Employee employee = new Employee();
					
					employee.setId(id);
					employee.setName(name);
					employee.setEmail(email);
					employee.setPassword(password);
					employee.setPhone(phone);
					employee.setDob(dob);
					employee.setDoj(doj);
					
					return employee;					
				}
				return null;
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				return null;
			}
	    	  
	      }
	      
  }


  









