package com.java.day11;

import java.util.HashMap;

public class Employee_scenario {

	public static void main(String[] args) {
		HashMap<Integer,String> emp = new HashMap<>();
		
		emp.put(101,"Anbu");
		emp.put(102,"vel");
		emp.put(103,"maran");
		
		System.out.println(emp);
	//lets insert exisitng id
		
		emp.put(101, "Anbuvel");
		
		System.out.println(emp);

	}

}
