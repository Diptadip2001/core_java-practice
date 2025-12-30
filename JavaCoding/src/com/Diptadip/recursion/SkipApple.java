package com.Diptadip.recursion;

public class SkipApple {
	static String skip(String ch,String p) {
		if(p.isEmpty()){
			return ch;
		}
		if(p.startsWith("apple")) {
			return skip(ch,p.substring(5));
		}
		else {
			return skip(ch+p.charAt(0),p.substring(1));
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(skip("","appleisaboy"));

	}

}
