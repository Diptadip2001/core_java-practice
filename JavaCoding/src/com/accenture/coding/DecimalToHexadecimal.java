package com.accenture.coding;

public class DecimalToHexadecimal {
	public static String decimalToHexadecimal(int b) {
		String s=Integer.toHexString(b);
		return s;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=124;
		System.out.println(decimalToHexadecimal(n));

	}

}
