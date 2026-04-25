package com.tcs.jdbc_servlet_prepared_statement_crud_operation.collection.practice;

import java.util.ArrayList;
import java.util.List;

public class CollecttionExample {
	public static void main(String[] args) {
		
		List<Integer> list = new ArrayList<>();
		
		list.add(12);
		list.add(876);
		
		for (Integer list1 : list) {
			
			if(list1%2==0)
			{
				System.out.println(list1);
			}
			
			
		}
		

		
		
	}

}
