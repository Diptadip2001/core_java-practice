package com.jspider.string;

public class ReverseSentence {
	public static String reverse(String str) {
		String str1[]=str.split(" ");
		StringBuilder sb=new StringBuilder();
		for(int i=str1.length-1;i>=0;i--) {
			if(i>=0) {
				sb.append(str1[i]).append(" ");
			}
		}
		return sb.toString();
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="Ram is good";
		System.out.println(reverse(str));

	}

}
