package com.mycode;

import java.util.Stack;

public class PallindromeUsingStack2 {
	public static boolean pallindrom(String str) {
		Stack<Character>st1=new Stack<>();
		 str=str.toLowerCase();
		for(int i=0;i<str.length();i++) {
			char ch=str.charAt(i);
			st1.push(ch);
			
		}
		for(int i=0;i<str.length();i++) {
			if(st1.pop() !=str.charAt(i)) {
				return false;
			}
		}
		return true;
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="Madam";
		System.out.println(pallindrom(str));

	}

}
