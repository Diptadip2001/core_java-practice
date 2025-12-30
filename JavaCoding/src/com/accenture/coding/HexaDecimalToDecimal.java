package com.accenture.coding;

public class HexaDecimalToDecimal {
	public static int hexadecimalTodecimal(String s) {
		int b=Integer.parseInt(s,16);
		return b;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="7c";
		System.out.println(hexadecimalTodecimal(s));

	}

}
