package com.StringProblem;

import java.util.Arrays;

public class SortCharacters {
	public static String sort(String str) {
		str=str.toLowerCase();
		char ch[]=str.toCharArray();
		Arrays.sort(ch);
		String str1=new String(ch);
		return str1;
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="zxcbg";
		System.out.println(sort(str));

	}

}
