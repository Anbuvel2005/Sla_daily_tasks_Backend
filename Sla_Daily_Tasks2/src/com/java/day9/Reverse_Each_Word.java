package com.java.day9;

import java.util.Scanner;

public class Reverse_Each_Word {

	public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);

		    String sentence = sc.nextLine();

		    String[] words = sentence.split(" ");

		    for(int i = 0; i < words.length; i++) {

		        for(int j = words[i].length() - 1; j >= 0; j--) {

		            System.out.print(words[i].charAt(j));
		        }

		        System.out.print(" ");
		    }

		    sc.close();

	}

}
