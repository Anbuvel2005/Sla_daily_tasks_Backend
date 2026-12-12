package com.java.day10;

import java.util.Vector;

public class StudentRecords {
		public static void main(String[] args) {

		        Vector<String> students = new Vector<>();

		        students.add("Anbu");
		        students.add("Arun");
		        students.add("Kumar");
		        students.add("Ravi");
		        students.add("Vijay");

		        System.out.println("Student Records:");

		        for (String student : students) {
		            System.out.println(student);
		        }

		        students.add("Ram");

		        System.out.println("After adding: " + students);
		    }
		}

	
