package com.java.day10;

import java.util.LinkedList;

public class MusicPlayer {
	public static void main(String[] args) {
		LinkedList<String> list = new LinkedList<>();
		
		list.add("ilayaraja");
		list.add("sam cs");
		list.add("aditya");
		
		list.addFirst("Arr");
		System.out.println(list);
		list.addLast("Ani");
		System.out.println(list);
		
		
		for(String song:list) {
			System.out.println(song);
		}
		
		
		
		
	}

}
