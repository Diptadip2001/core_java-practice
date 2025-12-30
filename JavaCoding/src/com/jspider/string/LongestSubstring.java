package com.jspider.string;

public class LongestSubstring {
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int max=Integer.MIN_VALUE;
		String longest="";
		String str="abcd";
		for(int i=0;i<str.length();i++) {
			for(int j=i+1;j<=str.length();j++) {
				String str1=str.substring(i,j);
				if(str1.length()>max) {
					max=str1.length();
					longest=str1;
				}
			}
		}
		System.out.println(longest);
		
		

	}

}
