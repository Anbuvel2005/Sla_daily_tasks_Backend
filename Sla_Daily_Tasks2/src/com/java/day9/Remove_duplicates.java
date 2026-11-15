package com.java.day9;

public class Remove_duplicates {

	public static void main(String[] args) {
String str = "programming";
		
		String res = "";
		
		char[] ch = str.toCharArray();
		
		for(int i=0;i<ch.length;i++) {
			
			boolean isduplicate = false;
			
			for(int j=0;j<i;j++) {
				if(ch[i] == ch[j]) {
					isduplicate = true;
					break;
				}
			}
			
			if(!isduplicate) {
				res += ch[i];
			}
		}
		
		System.out.print(res);

	}

}
