package com.practice.coding;

public class DecimalToHexaDecimal {
	public static String decimalTohexadecimal(int num) { 
		String s=" ";
		while(num!=0) {
			int rem=num%16;
			if(rem>9&&rem<16) {
				s=(char)(rem+55)+s;
			}
			else {
				s=rem+s;
			}
			num/=16;
		}
		return s;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=31;
		System.out.println(decimalTohexadecimal(n));

	}

}
