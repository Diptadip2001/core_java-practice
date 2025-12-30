package com.mycode;

import java.util.Scanner;
import java.util.Stack;

public class redundant {
	public static boolean checkRedundant(String str) {
		Stack<Character>st1=new Stack<>();
		int count=0;
		for(int i=0;i<str.length();i++) {
			char ch=str.charAt(i);
			if(ch==')') {
				while(!st1.isEmpty()&&st1.peek()!='(') {
					count+=1;
					st1.pop();
				}
				if(count==0||count==1) {
					return true;
				}
				st1.pop();
				count=0;
			}
			else {
				st1.push(ch);
			}
		}
		return false;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sr = new Scanner(System.in);
    	String expression = sr.next();
    	System.out.println(redundant.checkRedundant(expression));

	}

}
