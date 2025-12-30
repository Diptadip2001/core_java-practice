package com.StringProblem;

import java.util.Stack;

public class MinimumBracketReversal {
	static int bracketreverals(String str) {
		Stack<Character>st1=new Stack<>();
		int count=0;
		for(int i=0;i<str.length();i++) {
			char ch=str.charAt(i);
			if(ch=='{') {
				st1.push(ch);
			}
			else {
				if(st1.isEmpty()) {
					st1.push(ch);
				}
				else if(st1.peek()=='}') {
					st1.push(ch);
				}
				else if(st1.peek()=='{') {
					
					st1.pop();
				}
			}
		}
		while(!st1.isEmpty()) {
			char ch1=st1.pop();
			char ch2=st1.pop();
			if(ch1==ch2) {
				count++;
			}
			else {
				count+=2;
			}
		}
		return count;
	}
	public static void main(String[] args) {
		String str="{{{{}}";
		System.out.println(bracketreverals(str));
	}

}
