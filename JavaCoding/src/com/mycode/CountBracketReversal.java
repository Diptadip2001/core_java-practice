package com.mycode;

import java.util.Stack;

public class CountBracketReversal {
	public static int countBracket(String str) {
		if(str.length()%2!=0) {
			return -1;
		}
		Stack<Character>st1=new Stack<>();
		int count=0;
		for(int i=0;i<str.length();i++) {
			char ch=str.charAt(i);
			if(ch=='(') {
				st1.push(ch);
			}
			if(st1.isEmpty()) {
				st1.push(ch);
			}
			else if(st1.peek()==')') {
				st1.push(ch);
			}
			else if (st1.peek()=='(') {
				st1.pop();
			}
		}
		while(!st1.isEmpty()) {
		char ch2=st1.pop();
		char ch3=st1.pop();
		if(ch2==ch3) {
			count+=1;
		}
		else {
			count=count+2;
		}
		}
		return count;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="(((())";
		System.out.println(countBracket(str));

	}

}
