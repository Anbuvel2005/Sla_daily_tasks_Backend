package com.java.day11;

import java.util.TreeMap;

public class Ascending_order {
    public static void main(String[] args) {

        TreeMap<Integer, String> students = new TreeMap<>();

        students.put(103, "Anbu");
        students.put(101, "Kumar");
        students.put(105, "Arun");
        students.put(102, "Vijay");

        System.out.println(students);
        
        // Inserting duplicate key
        students.put(101, "Rahul");

        System.out.println(students);
    }
}
