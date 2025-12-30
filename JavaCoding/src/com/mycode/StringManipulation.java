package com.mycode;

public class StringManipulation {
	public static String manipulation(String str,int n) {
		StringBuilder sb=new StringBuilder();
		char ch[]=str.toCharArray();
		int i=0;
		while(i<n) {
			char temp=ch[i];
			ch[i]=ch[n-1];
			ch[n-1]=temp;
			i++;
			n--;
		}
		for(i=0;i<ch.length;i++) {
			sb.append(ch[i]);
		}
		return sb.toString();
//		return String.valueOf(ch);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="abcdef";
		String def=manipulation(str, 3);
		System.out.println(def);

	}

}
