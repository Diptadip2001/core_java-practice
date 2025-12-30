package com.mycode;

public class largestWord {
	public static String largest(String str) {
		String str1[]=str.split(" ");
		int max=Integer.MIN_VALUE;
		String str2=""; 
		for(String i:str1) {
			if(i.length()>max) {
				max=i.length();
				str2=i;
			}
		
			
		}
		return str2;
		
				}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="I am a boy";
				System.out.println(largest(str));

	}

}
