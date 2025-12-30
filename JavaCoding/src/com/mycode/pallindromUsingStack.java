package com.mycode;

import java.util.Stack;

public class pallindromUsingStack {
	public static boolean pallindrome(String str) {
		Stack<Character>st1=new Stack<>();
		StringBuilder sb=new StringBuilder();
		str=str.toLowerCase();
		for(char ch:str.toCharArray()) {
			st1.push(ch);
		}
		
		while(!st1.isEmpty()) {
			sb.append(st1.pop());
		}
		return str.equals(sb.toString());
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="Madam";
		System.out.println(pallindrome(str));

	}

}
