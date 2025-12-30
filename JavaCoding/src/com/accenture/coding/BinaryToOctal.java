package com.accenture.coding;

public class BinaryToOctal {
	public static String binaryToDecimal(int n) {
		String y=Integer.toString(n);
		int s=Integer.parseInt(y,2);
		String b=Integer.toString(s);
		return b;
	}
	public static String decimalToOctal(String s) {
		int n=Integer.parseInt(s);
		return Integer.toOctalString(n);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=1011;
		String s=binaryToDecimal(n);
	
		String b=decimalToOctal(s);
		System.out.println(b);

	}

}
