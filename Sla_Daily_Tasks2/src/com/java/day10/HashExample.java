package com.java.day10;

import java.util.HashSet;

public class HashExample {
    public static void main(String[] args) {

        HashSet<String> emails = new HashSet<>();

   
        emails.add("anbu@gmail.com");
        emails.add("arun@gmail.com");
        emails.add("kumar@gmail.com");
        emails.add("ravi@gmail.com");
        emails.add("vijay@gmail.com");

     
        emails.add("anbu@gmail.com");

   
        System.out.println("Registered Emails:");

        for (String email : emails) {
            System.out.println(email);
    }
        
        System.out.println(emails);
        

        System.out.println("Total Emails: " + emails.size());
    }
}