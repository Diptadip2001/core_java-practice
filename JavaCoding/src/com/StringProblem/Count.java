package com.StringProblem;

import java.util.Scanner;

public class Count {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		String s=sc.nextLine();
		s=s.toLowerCase();
		int vowels=0;
		int consonent=0;
		int whitespace=0;
		for(int i=0;i<s.length();i++) {
			if(s.charAt(i)=='a'||s.charAt(i)=='e'||s.charAt(i)=='i'||s.charAt(i)=='o'||s.charAt(i)=='u') {
				vowels++;
			}
			else if(s.charAt(i)==' ') {
				whitespace++;
			}
			else {
				consonent++;
			}
		}
		System.out.println("Vowels count is "+vowels+" Consonents count is "+consonent+" White space count is "+whitespace);
	}
	

}
