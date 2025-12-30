package com.Diptadip.recursion;

public class SumOfProductsDigits {
	static int sumofdigits(int n) {
		if(n%10==n) {
			return n;
		}
		return (n%10)+sumofdigits(n/10);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method 
		int n=5432;
		System.out.println(sumofdigits(n));

	}

}
