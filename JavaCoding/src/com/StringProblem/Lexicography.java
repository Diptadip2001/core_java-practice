package com.StringProblem;

import java.util.HashMap;

public class Lexicography {
	public static String lexicographic(String str) {
		HashMap<Character,Character>h1=new HashMap<>();
		StringBuilder sb=new StringBuilder();
		
		for(int i=0;i<str.length();i++) {
		char ch=str.charAt(i);
		char nextChar=(char)((ch=='z')?'a':(ch=='Z')?'A':(ch+1));
		h1.put(ch, nextChar);
		}
		for(int i=0;i<str.length();i++) {
			sb.append(h1.get(str.charAt(i)));
		}
		return sb.toString();
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str = "geeks";
        int n = str.length();
 
        System.out.println(lexicographic(str));

	}

}
