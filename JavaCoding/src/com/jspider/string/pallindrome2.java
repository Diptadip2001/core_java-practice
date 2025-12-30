package com.jspider.string;

public class pallindrome2 {
	public static boolean isPallindrome(String str) {
		int i=0;
		int j=str.length()-1;
		while(i<j) {
			if(str.charAt(i)!=str.charAt(j)) {
			return false;
			}
			i++;
			j--;
		}
		return true;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="Malayalam";
		str=str.toLowerCase();
		System.out.println(isPallindrome(str));
	}

}
