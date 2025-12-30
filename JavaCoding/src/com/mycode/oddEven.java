package com.mycode;

public class oddEven {
	public static boolean isOddEven(int a) {
		if(a%2==0) {
			return true;
		}
		else {
			return false;
		}
	}
	public static void output(String str,String str2) {
		int count1=0;
		int count2=0;
		for(char ch:str.toCharArray()) {
			if(ch==' ') {
				count1++;
			}
		}
		for(char ch:str2.toCharArray()) {
			if(ch==' ') {
				count2++;
			}
		}
		if(isOddEven(Math.abs(count1-count2))) {
			System.out.println("Even"+Math.abs(count1-count2));
		}
		else {
			System.out.println("Odd"+Math.abs(count1-count2));
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="He ll o W or ld";
		String str2="Hello World";
		output(str, str2);

	}

}
