package com.Diptadip.recursion;

public class PrintNames {
	static void print(int n) {
		if(n==0)
			return;
		System.out.println("Diptadip");
		 print(n-1);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=5;
		print(n);

	}

}
