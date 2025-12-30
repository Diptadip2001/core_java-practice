package com.mycode;

public class Demo {
	
	
	public static String wordlowercase(String str) {
		StringBuilder sb=new StringBuilder();
		for(int i=0;i<str.length();i++) {
			char ch=str.charAt(i);
			if(i>0&&Character.isUpperCase(ch)) {
				sb.append("");
				
			}
			sb.append(Character.toLowerCase(ch));
		}
		return sb.toString();
		
	}

	public static void main(String[] args) {
		String str="Hey Diptadip";
		System.out.println(wordlowercase(str));

	}

}
