package com.Diptadip.recursion;

public class AllNumbers {
	static void numbers(int n,int multiplier) {
		if(multiplier>10) {
			return ;
		}
		System.out.println(n+"*"+multiplier+"="+n*multiplier);
		 numbers(n, multiplier+1);;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=7;
		numbers(7, 1);

	}

}
