package com.tcs.jdbc_servlet_prepared_statement_crud_operation.controller;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.tcs.jdbc_servlet_prepared_statement_crud_operation.dao.EmployeeDao;
import com.tcs.jdbc_servlet_prepared_statement_crud_operation.dto.Employee;

public class InsertMultipleEmployeeController {
	
	public static void main(String[] args) {
		
		Employee e1 = new Employee();
		
		e1.setId(62321);
		e1.setName("Roshan");
		e1.setEmail("roshan@gmail.com");
		e1.setPassword("roshan#123");
		e1.setPhone(8286893456L);
		e1.setDob(LocalDate.parse("2003-10-10"));
		e1.setDoj(LocalDate.parse("2026-06-10"));
		
        Employee e2 = new Employee();
		
		e2.setId(21321);
		e2.setName("Vishal");
		e2.setEmail("vishal@gmail.com");
		e2.setPassword("vishal#123");
		e2.setPhone(8243893423L);
		e2.setDob(LocalDate.parse("2001-10-10"));
		e2.setDoj(LocalDate.parse("2025-06-10"));
		
		
        Employee e3 = new Employee();
		
		e3.setId(87321);
		e3.setName("Amita");
		e3.setEmail("amita@gmail.com");
		e3.setPassword("amits#123");
		e3.setPhone(8526893456L);
		e3.setDob(LocalDate.parse("2002-10-10"));
		e3.setDoj(LocalDate.parse("2025-06-10"));
		
		List<Employee> employees = new ArrayList<Employee>();
		employees.add(e1);
		employees.add(e2);
		employees.add(e3);
		
		EmployeeDao dao = new EmployeeDao();
		dao.saveMultipleEmployeeDao(employees);
		
	}

}

