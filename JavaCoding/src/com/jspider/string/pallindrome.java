package com.jspider.string;

import java.util.Stack;

class pallindrome{
	static boolean isPallindrome(String str) {
		Stack<Character>st1=new Stack<>();
		StringBuilder sb=new StringBuilder();
		for(int i=str.length()-1;i>=0;i--) {
			st1.add(str.charAt(i));
			
		}
		while(!st1.isEmpty()) {
			sb.append(st1.pop());
		}
			return str.equals(sb.toString());
	}
	public static void main(String[] args) {
		String str="Malayalam";
		str.toLowerCase();
		System.out.println(isPallindrome(str));
	}
}
