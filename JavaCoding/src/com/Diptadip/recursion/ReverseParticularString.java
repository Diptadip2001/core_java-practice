package com.Diptadip.recursion;

public class ReverseParticularString {
	public static String revserseString(String str) {
		char ch[]=str.toCharArray();
		int i=0;int j=ch.length-1;
		while(i<j) {
			char temp=ch[i];
			ch[i]=ch[j];
			ch[j]=temp;
			i++;
			j--;
		}
		return new String(ch);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String reverseString1="abc123";
		String revserse="abc";
		String str=revserseString(revserse);
		System.out.println(reverseString1.replace(revserse, str));

	}

}
