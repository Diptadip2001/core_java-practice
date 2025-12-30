package com.mycode;

import java.util.Stack;

public class redundancy {
	public static boolean isRedundant(String str) {
		Stack<Character>st1=new Stack<>();
		int count=0;
		for(int i=0;i<str.length();i++) {
			char c=str.charAt(i);
			if(c==')') {
				while(!st1.isEmpty()&&st1.peek()!='(') {
					st1.pop();
					count++;
				}
				if(count==0||count==1) {
					return true;
				}
				st1.pop();
				count=0;
				
			}
			else {
				st1.push(c);
			}
		}
		return false;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="(a+b)";
		System.out.println(isRedundant(str));

	}

}
