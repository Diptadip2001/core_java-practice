package com.Diptadip.recursion;

public class Number {
	static int number(int n) {
		if(n==1) {
			return n;
		}
		System.out.println(n);
		return number(n-1);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=5;
		System.out.println(number(n));
	}

}
