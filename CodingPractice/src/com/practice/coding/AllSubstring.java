package com.practice.coding;

import java.util.ArrayList;

public class AllSubstring {
	public static ArrayList<String> substring(String str){
		ArrayList<String>al=new ArrayList<>();
		for(int i=0;i<str.length();i++) {
			for(int j=i+1;j<=str.length();j++) {
				String str1=str.substring(i, j);
				al.add(str1);
			}
		}
		return al;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<String>al=substring("abc");
		System.out.println(al);

	}

}
