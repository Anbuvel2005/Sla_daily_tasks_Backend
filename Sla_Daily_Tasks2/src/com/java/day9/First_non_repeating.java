package com.java.day9;

public class First_non_repeating {

	public static void main(String[] args) {
	String str=	"swiss";
	
    for(int i=0;i<str.length();i++) {
    	
    	int count = 0;
    	for(int j=i+1;j<str.length();j++) {
    		if(str.charAt(i) == str.charAt(j)) {
    			count++;
    		}
    	}
    	
    	if(count == 0) {
    		System.out.println(str.charAt(i));
    		break;
    	}
    }
	
	}

}
