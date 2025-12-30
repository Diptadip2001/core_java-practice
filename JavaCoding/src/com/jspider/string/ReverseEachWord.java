package com.jspider.string;

public class ReverseEachWord {
	public static String reverse(String str) {
		String str1[]=str.split(" ");
		StringBuilder sb=new StringBuilder();
//		for(String i:str1) {
//			char ch[]=i.toCharArray();
//			for(int j=ch.length-1;j>=0;j--) {
//				sb.append(ch[j]).toString();
//			}
//			sb.append(" ");
//			
//		}
		for (String word : str1) {
            sb.append(new StringBuilder(word).reverse().toString());
            sb.append(" ");
        }
        return sb.toString().trim();
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="Ram is good";
		System.out.println(reverse(str));

	}

}
