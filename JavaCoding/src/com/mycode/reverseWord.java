package com.mycode;
//reverse each word in a string
public class reverseWord {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="reverse each word in a string";
		String abc="";
		String words[]=str.split(" ");
		for(String w:words) {
			StringBuilder sb=new StringBuilder(w);
			 abc=abc+sb.reverse().append(" ").toString();
		}
		System.out.println(abc);
		
		
		

	}

}
