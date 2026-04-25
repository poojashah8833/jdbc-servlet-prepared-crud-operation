package com.tcs.jdbc_servlet_prepared_statement_crud_operation.controller;

import java.util.Scanner;

import com.tcs.jdbc_servlet_prepared_statement_crud_operation.dao.EmployeeDao;
import com.tcs.jdbc_servlet_prepared_statement_crud_operation.dto.Employee;

public class updateEmployeeNameByIdController {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("enter employee id to update employeeName: ");
		
		int id = sc.nextInt();
		
		System.out.println("enter new employee name: ");
		
		String name = sc.next();
		
		EmployeeDao dao = new EmployeeDao();
		
		boolean b = dao.updateEmployeeNameByEmployeeIdDao(name, id);
		
		/*
		String msg = b?"updated":"something went wrong";
		System.out.println(msg);
		*/
		
		if(b) {
			System.out.println("data updated");
			
			Employee emp = dao.getEmployeeByIdDao(id);
			
			System.out.println("updated employee is..............");
			System.out.println(emp);
		}
	}

}






