package com.java.day9;

public class Second_Most_Repeated {

    public static void main(String[] args) {

        String str = "aabbcccdddd";

        int max = 0;
        int secondMax = 0;

        char first = ' ';
        char second = ' ';

        for(int i = 0; i < str.length(); i++) {

            int count = 0;

            for(int j = 0; j < str.length(); j++) {

                if(str.charAt(i) == str.charAt(j)) {
                    count++;
                }
            }

            if(count > max) {

                secondMax = max;
                second = first;

                max = count;
                first = str.charAt(i);
            }

            else if(count > secondMax && count < max) {

                secondMax = count;
                second = str.charAt(i);
            }
        }

        System.out.println(second + " (frequency: " + secondMax + ")");
    }
}