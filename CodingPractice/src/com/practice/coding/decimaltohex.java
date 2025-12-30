package com.practice.coding;

public class decimaltohex {
	public static String hex(int decimal) {
		String str="";
		while(decimal!=0) {
			int rem=decimal%16;
			if(rem>9 && rem<16) {
				str=(char)(rem+55)+str;
			}
			else {
				str=rem+str;
			}
			decimal/=16;
		}
		return str;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(hex(55));

	}

}
