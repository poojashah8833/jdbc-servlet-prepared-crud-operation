package com.tcs.jdbc_servlet_prepared_statement_crud_operation.controller;

import java.util.List;

import com.tcs.jdbc_servlet_prepared_statement_crud_operation.dao.EmployeeDao;
import com.tcs.jdbc_servlet_prepared_statement_crud_operation.dto.Employee;

/**
 * GetAllEmployeeController
 * 
 */
   public class GetAllEmployeeController {
	
	public static void main(String[] args) {
		
		EmployeeDao dao = new EmployeeDao();
		
		List<Employee> employees = dao.getAllEmployeeDao();
		
		for (Employee employee : employees) {
			
			System.out.println(employee);		
		}
		
	}

 }
   
   
   
   
   
   
   
   
