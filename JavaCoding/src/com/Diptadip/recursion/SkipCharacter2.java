package com.Diptadip.recursion;

public class SkipCharacter2 {
	static String skip(String ch,String p) {
		if(p.isEmpty()) {
			return ch;
		}
		char ch1=p.charAt(0);
		if(ch1=='a') {
			return skip(ch,p.substring(1));
		}
		else {
		return skip(ch+ch1,p.substring(1));
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(skip("", "aaaabcccda"));
	}

}
