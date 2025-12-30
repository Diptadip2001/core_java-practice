package com.mycode;

public class PrintName {
	public static void print(int n) {
		String name="Diptadip";
		if(n==100) 
				return;
		
		System.out.println("RCB");
		System.out.println("KOHLI");
		System.out.println("MAXWELL");
		System.out.println("FAF");
		System.out.println("SIRAJ");
		print(n+1);
		 
		 
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=0;
		print(n);

	}

}

