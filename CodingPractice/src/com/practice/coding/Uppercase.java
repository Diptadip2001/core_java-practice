package com.practice.coding;

public class Uppercase {
	public static String upper(String str) {
		StringBuilder sb=new StringBuilder(str);
		for(int i=0;i<sb.length();i++) {
			if((i==0||i==sb.length()-1)||(sb.charAt(i-1)==' ' && sb.charAt(i)!=' ')||(sb.charAt(i+1)==' ' && sb.charAt(i)!=' ')) {
				if(Character.isLowerCase(sb.charAt(i))) {
					sb.setCharAt(i, Character.toUpperCase(sb.charAt(i)));
				}
			}
		}
		return new String(sb);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="diptadip is a good boy";
		System.out.println(upper(str));

	}

}
