package com.java.day10;

import java.util.Stack;

public class Stack_Example {
    public static void main(String[] args) {

        Stack<String> operations = new Stack<>();

       
        operations.push("Type A");
        operations.push("Type B");
        operations.push("Type C");
        operations.push("Copy Text");
        operations.push("Paste Text");

        System.out.println("All Operations: " + operations);

       
        System.out.println("Latest Operation: " + operations.peek());

    
        System.out.println("Undo Operation: " + operations.pop());

        System.out.println("Remaining Operations: " + operations);
    }
}