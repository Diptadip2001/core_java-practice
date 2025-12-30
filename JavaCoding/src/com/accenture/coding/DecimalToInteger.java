package com.accenture.coding;

public class DecimalToInteger {
	public static int decimalTointeger(int s) {
		String n=Integer.toBinaryString(s);
		int b=Integer.parseInt(n);
		return b;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=11;
		System.out.println(decimalTointeger(n));

	}

}
