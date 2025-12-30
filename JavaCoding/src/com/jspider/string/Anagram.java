package com.jspider.string;

import java.util.Arrays;

public class Anagram {
	public static boolean isAnagaram(String str1,String str2) {
		if(str1.length()!=str2.length()) {
			return false;
		}
		str1=str1.toLowerCase();
		str2=str2.toLowerCase();
		char[] ch1=str1.toCharArray();
		char[] ch2=str2.toCharArray();
		Arrays.sort(ch1);
		Arrays.sort(ch2);
		boolean result=Arrays.equals(ch1, ch2);
		return result;
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str1="Race";
		String str2="Care";
		boolean result=isAnagaram(str1, str2);
		if(result) {
			System.out.println("Anagram");
		}
		else {
			System.out.println("Not anagram");
		}

	}

}
