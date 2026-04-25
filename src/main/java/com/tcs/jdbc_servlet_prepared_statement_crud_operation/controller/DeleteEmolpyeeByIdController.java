package com.tcs.jdbc_servlet_prepared_statement_crud_operation.controller;

import java.util.Scanner;

import com.tcs.jdbc_servlet_prepared_statement_crud_operation.dao.EmployeeDao;

public class DeleteEmolpyeeByIdController {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("enter employee id to delete employee:");
		
         int id = sc.nextInt();
         
		EmployeeDao dao = new EmployeeDao();
		
		boolean b = dao.deleteEmployeByIdDao(id);
		
		String msg = b?"deleted":"something went wrong";
		System.out.println(msg);

		
	}

}


