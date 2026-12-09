package com.java.day10;

import java.util.Vector;

public class StudentRecords {
		public static void main(String[] args) {

		        Vector<String> students = new Vector<>();

		        // Adding 5 records
		        students.add("Anbu");
		        students.add("Arun");
		        students.add("Kumar");
		        students.add("Ravi");
		        students.add("Vijay");

		        // Display records
		        System.out.println("Student Records:");

		        for (String student : students) {
		            System.out.println(student);
		        }

		        // Adding another record
		        students.add("Ram");

		        System.out.println("After adding: " + students);
		    }
		}

	