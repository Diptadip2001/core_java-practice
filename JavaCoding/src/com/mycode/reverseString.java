package com.mycode;

public class reverseString {
	public static String reverseSpecial(String str) {
		char ch[]=str.toCharArray();
		int i=0;
		int j=ch.length-1;
		while(i<j) {
			if(!Character.isAlphabetic(ch[i])) {
				i++;
			}
			else if(!Character.isAlphabetic(ch[j])) {
				j--;
			}
			else {
				char temp=ch[i];
				ch[i]=ch[j];
				ch[j]=temp;
				i++;
				j--;
			}
		}
		String str1=new String(ch);
		return str1;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="abcd@gh";
		String str1=reverseSpecial(str);
		System.out.println(str1);

	}

}
