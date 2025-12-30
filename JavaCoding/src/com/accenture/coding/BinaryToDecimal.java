package com.accenture.coding;

public class BinaryToDecimal {
	public static int b2d(int binary) {
		String n=Integer.toString(binary);
		return Integer.parseInt(n,2);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=1011;
		System.out.println(b2d(n));
		

	}

}
