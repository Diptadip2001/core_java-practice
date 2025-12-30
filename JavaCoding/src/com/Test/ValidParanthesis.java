package com.Test;

import java.util.Stack;

public class ValidParanthesis {
	public static boolean valid(String str) {
		Stack<Character>st1=new Stack<>();
		for(int i=0;i<str.length();i++) {
			char ch=str.charAt(i);
			if(ch=='('||ch=='{'||ch=='[') {
				st1.push(ch);
			}
			switch (ch) {
			case ')': {
				
				if(st1.peek()=='(') {
					st1.pop();
				}
				else {
					return false;
				}
				break;
			}
			case '}':{
				if(st1.peek()=='{') {
					st1.pop();
				}
				else {
					return false;
				}
				break;
			}
			case ']':{
				if(st1.peek()=='[') {
					st1.pop();
				}
				else {
					return false;
				}
				break;
			}
			}
			
		}
		return st1.isEmpty();
	}
		

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s = "{()}[]";
		System.out.println(valid(s));
	}

}
