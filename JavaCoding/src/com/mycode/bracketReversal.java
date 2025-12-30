package com.mycode;

import java.util.Scanner;
import java.util.Stack;

public class bracketReversal {
public static int reversalCount(String input) {
	if(input.length()%2!=0) {
		return -1;
	}
	Stack<Character>st1=new Stack<>();
	int count=0;
	for(int i=0;i<input.length();i++) {
		char c=input.charAt(i);
		if(c=='{') {
			st1.push(c);
		}
		else {
			if(st1.isEmpty()) {
				st1.push(c);
			}
			else if(st1.peek()=='}') {
				st1.push(c);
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
			count+=1;
		}
		else {
			count+=2;
		}
	}
	return count;
	
}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sr = new Scanner(System.in);
	        String ch = sr.next();
	    	System.out.println(bracketReversal.reversalCount(ch));


	}

}
