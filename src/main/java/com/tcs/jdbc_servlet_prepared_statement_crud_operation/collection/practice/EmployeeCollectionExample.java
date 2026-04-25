package com.tcs.jdbc_servlet_prepared_statement_crud_operation.collection.practice;

import java.time.LocalDate;

import com.tcs.jdbc_servlet_prepared_statement_crud_operation.dto.Employee;

public class EmployeeCollectionExample {
	
	public static void main(String[] args) {
		
		Employee e1 = new Employee();
		
		e1.setName("Alka");
		e1.setEmail("alka45@gmail.com");
		e1.setPassword("alka@123");
		e1.setId(2304);
		e1.setPhone(824735353);
		e1.setDob(LocalDate.parse("2007-11-08"));
		e1.setDoj(LocalDate.parse("2024-07-02"));
		
	}

}
