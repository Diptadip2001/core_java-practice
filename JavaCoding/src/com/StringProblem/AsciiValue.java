package com.StringProblem;

import java.util.Scanner;

public class AsciiValue {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Please Enter a String");
		Scanner sc=new Scanner(System.in);
		String s=sc.nextLine();
//		 s=s.replaceAll("[aeiouAEIOU]", " ").trim();
//		 s=s.replaceAll("\\s", "").trim();
		String str=" ";
		for(int i=0;i<s.length();i++) {
			if(Character.isAlphabetic(s.charAt(i))) {
				str=str+s.charAt(i);
			}
		}
		System.out.println(str.trim());
	}

}
