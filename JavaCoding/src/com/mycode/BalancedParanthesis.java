package com.mycode;

import java.util.Stack;

public class BalancedParanthesis {
	public static boolean balancedParanthesis(String str) {
		Stack<Character> stack1=new Stack<Character>();
		for(int i=0;i<str.length();i++) {
			char x=str.charAt(i);
			if(x=='('||x=='{'||x=='[') {
				stack1.push(x);
//				continue;
			}
			char check;
			switch(x) {
			case ')':
				check=stack1.pop();
				if(check=='{'||check=='[')
					return false;
					break;
			case '}':
				check=stack1.pop();
				if(check=='('||check=='[')
					return false;
					break;
			case ']':
				check=stack1.pop();
				if(check=='('||check=='[')
					return false;
					break;
			}
		}
		
		return stack1.isEmpty();
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="()(())";
		if(balancedParanthesis(str)) {
			System.out.println("True");
		}
		else {
			System.out.println("False");
		}

	}

}
