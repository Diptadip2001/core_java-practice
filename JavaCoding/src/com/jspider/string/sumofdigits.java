package com.jspider.string;

public class sumofdigits {
	public static int sumOfDigits(String str) {
		int sum=0;
		for(int i=0;i<str.length();i++) {
			char ch=str.charAt(i);
			if((ch>='0')&&(ch<='9')) {
				sum+=ch-'0';
			}
		}
		return sum;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="abcd8964";
		System.out.println(sumOfDigits(str));

	}

}
