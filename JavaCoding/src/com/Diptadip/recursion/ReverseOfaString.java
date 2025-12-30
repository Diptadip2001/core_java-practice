package com.Diptadip.recursion;

public class ReverseOfaString {
	static String reverse(String s) {
		if(s.isEmpty()) {
			return s;
		}
		return reverse(s.substring(1))+s.charAt(0);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="Hello";
		System.out.println(reverse(s));

	}

}
