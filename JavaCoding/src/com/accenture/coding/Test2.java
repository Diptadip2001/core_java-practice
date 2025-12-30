package com.accenture.coding;

public class Test2 {
	public static String reverse(String str) {
		String str1[]=str.split("\\.");
		StringBuilder sb=new StringBuilder();
		int i=0;
		int j=str1.length-1;
		for(int k=str1.length-1;k>=0;k--) {
			
				sb.append(str1[k]);
				if(k>0) {
					sb.append(".");
				}
			
		}
		return sb.toString().trim();
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str2="A.lazy.dog";
		System.out.println(reverse(str2));
		

	}

}
