package com.Diptadip.recursion;

public class ProductOfNumber {
	static int product(int n) {
		if(n==1) {
			return n;
		}
		return n*product(n-1);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(product(5));

	}

}
