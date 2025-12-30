package com.jspider.string;

import java.util.ArrayList;

public class AllPossibleSubstring {
    public static ArrayList<String> allsubstring(String str) {
        ArrayList<String> al = new ArrayList<>();
        
        for(int i = 0; i < str.length(); i++) {
            for(int j = i + 1; j <= str.length(); j++) {
                al.add(str.substring(i, j));
            }
        }
        
        return al;
    }

    public static boolean isPalindrome(String str) {
        StringBuilder sb = new StringBuilder(str);
        String str2 = sb.reverse().toString();
        return str.equals(str2);
    }

    public static void main(String[] args) {
        String str = "abcba";
        ArrayList<String> al = allsubstring(str);
        System.out.println("All the pallindrome substrings are: ");
        int max=Integer.MIN_VALUE;
        String longestPallindrome=" ";
        for(String s : al) {
            if(isPalindrome(s)) {
            	if(s.length()>max) {
            		max=s.length();
            		longestPallindrome=s;
            		
            	}
            	
                
            }
        }
        System.out.println(longestPallindrome);
    }
}
