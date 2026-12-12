package com.java.day11;

import java.util.LinkedHashMap;

public class Maintains_Order {
    public static void main(String[] args) {

        LinkedHashMap<Integer, String> orders = new LinkedHashMap<>();

        orders.put(101, "Laptop");
        orders.put(102, "Mobile");
        orders.put(103, "Headphones");
        System.out.println(orders);

        // Inserting duplicate Order ID
        orders.put(101, "Keyboard");

        System.out.println(orders);
    }
}