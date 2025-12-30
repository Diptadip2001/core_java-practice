package com.practice.coding;

public class decimalToBinary {
	public static String d2b(int num) {
		String str="";
		while(num>0) {
			int rem=num%2;
			str=rem+str;
			num/=2;
			
		}
		return str;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int str=10;
		System.out.println(d2b(str));

	}

}
