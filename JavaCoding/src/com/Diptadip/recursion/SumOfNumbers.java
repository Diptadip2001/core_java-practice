package com.Diptadip.recursion;

public class SumOfNumbers {
	static int sum(int n) {
		if(n==1)
			return n;
		return n+sum(n-1);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=5;
		System.out.println(sum(n));

	}

}
