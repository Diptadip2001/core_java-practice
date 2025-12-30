package com.mycode;

public class firstAndLast {
	public static String convert(String str) {
		StringBuilder sb=new StringBuilder(str);
		for(int i=0;i<str.length();i++) {
			if(i==0||i==str.length()-1) {
				if((int)str.charAt(i)>=97) {
				sb.setCharAt(i, (char)((int)(str.charAt(i)-32)));
			}
		}
			else if(str.charAt(i)==' ') {
				if((int)str.charAt(i-1)>=97)
				sb.setCharAt(i-1, (char)((int)(str.charAt(i-1)-32)));
				if((int)str.charAt(i+1)>=97)
				sb.setCharAt(i+1, (char)((int)(str.charAt(i+1)-32)));
			}
	}
		return sb.toString();
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 String str = "take u forward is awesome";
		 System.out.println(convert(str));

	}

}
