package com.practice.coding;

public class StringReplace {
	public static String replace(String str,String toreplace) {
		String str2=" ";
		for(int i=toreplace.length()-1;i>=0;i--) {
			str2+=toreplace.charAt(i);
		}
		str=str.replace(toreplace,str2);
		return str;
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(replace("Diptadip", "Dip"));
	}

}
