package com.accenture.coding;

public class DecimalToOctal {
	public static int decimalToOctal(int n) {
		String s=Integer.toOctalString(n);
		int b=Integer.parseInt(s);
		return b;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int b=84;
		System.out.println(decimalToOctal(b));

	}

}
