package com.Diptadip.recursion;

public class SkipCharacter {
	static void skip(String p,String ch) {
		if(ch.isEmpty()) {
			System.out.println(p);
			return;
		}
		char ch1=ch.charAt(0);
		if(ch1=='a') {
		skip(p, ch.substring(1));
		}
		else{
			skip(p+ch1,ch.substring(1));
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		skip("", "aaaabcccda");

	}

}
