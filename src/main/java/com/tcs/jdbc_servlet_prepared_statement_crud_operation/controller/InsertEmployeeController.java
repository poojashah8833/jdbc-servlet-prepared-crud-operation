
package com.tcs.jdbc_servlet_prepared_statement_crud_operation.controller;
import java.time.LocalDate;

import com.tcs.jdbc_servlet_prepared_statement_crud_operation.dao.EmployeeDao;
import com.tcs.jdbc_servlet_prepared_statement_crud_operation.dto.Employee;

public class InsertEmployeeController {
	
	public static void main(String[] args) {
		
		EmployeeDao dao = new EmployeeDao();
		
		Employee employee = new Employee();
		
		employee.setId(2304);
		employee.setName("Alka");
		employee.setEmail("alka45@gmail.com");
		employee.setPassword("alka@123");
		employee.setPhone(824735353);
		employee.setDob(LocalDate.parse("2007-11-08"));
		employee.setDoj(LocalDate.parse("2024-07-02"));
		
		Employee employee2 = dao.saveEmployeeDao(employee);
		
		String msg1 = employee2!=null?"data inserted":"something went wrong";
		System.out.println(msg1);	
		
	}
	

}





