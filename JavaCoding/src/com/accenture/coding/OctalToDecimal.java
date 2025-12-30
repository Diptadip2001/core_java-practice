package com.accenture.coding;

public class OctalToDecimal {
	public static int octal2decimal(int n) {
		String b=Integer.toString(n);
		return Integer.parseInt(b,8);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=124;
		System.out.println(octal2decimal(n));

	}

}
