package com.tcs.jdbc_servlet_prepared_statement_crud_operation.controller;

import java.util.Scanner;

import com.tcs.jdbc_servlet_prepared_statement_crud_operation.dao.EmployeeDao;
import com.tcs.jdbc_servlet_prepared_statement_crud_operation.dto.Employee;

public class DisplayEmployeebyName {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Employee Name to display!");
		String name = sc.next();
		
		EmployeeDao dao = new EmployeeDao();
		
		 Employee emp = dao.getEmployeebyNameDao(name);
		 
		 System.out.println(emp);
	}

 }




