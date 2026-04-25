package com.tcs.jdbc_servlet_prepared_statement_crud_operation.controller;

import com.tcs.jdbc_servlet_prepared_statement_crud_operation.dao.EmployeeDao;
import com.tcs.jdbc_servlet_prepared_statement_crud_operation.dto.Employee;

public class GetEmployeebyEmailController {
	public static void main(String[] args) {
		
		Employee employee = new EmployeeDao().getEmployeeByEmailDao("roshan@gmail.com");
		
		if(employee!=null)
		{
			System.out.println(employee);
		}
		else {
			System.out.println("somethig went wrong");
		}
	}

}

