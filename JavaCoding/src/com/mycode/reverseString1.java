package com.mycode;

public class reverseString1 {
	public static String reverse(String str) {
		
		String str1[]=str.split(" ");
		StringBuilder sb=new StringBuilder();
		for(String str2:str1) {
//In your case, for each word in the input string, we create a new StringBuilder, reverse the word, and append it to the main StringBuilder that holds the final result. This approach ensures each word is reversed efficiently without unnecessary string manipulations.
			sb.append(new StringBuilder(str2).reverse()).append(" ");

		
		}
		return sb.toString().trim();
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="ram is good";
		System.out.println(reverse(str));

	}

}
