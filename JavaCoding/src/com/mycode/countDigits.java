package com.mycode;

public class countDigits {
	public static int noofDigits(String str) {
		int count=0;
		for(char ch:str.toCharArray()) {
			if(Character.isDigit(ch)) {
				count++;
			}
		}
		return count;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="abcd1234";
		System.out.println(noofDigits(str));

	}

}
