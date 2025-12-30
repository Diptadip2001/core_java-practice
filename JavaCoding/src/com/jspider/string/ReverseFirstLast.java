package com.jspider.string;

public class ReverseFirstLast {
	public static String firstandlast(String str) {
		String str1[]=str.split(" ");
		StringBuilder sb=new StringBuilder();
		
		for(String i:str1) {
			if(i.length()>1) {
			char ch[]=i.toCharArray();
			char temp=ch[0];
			ch[0] =ch[ch.length-1];
			ch[ch.length-1]=temp;
			sb.append(new String(ch)).append(" ");
			}
			else {
			sb.append(i).append(" ");
			}
		}
		return sb.toString().trim();
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="hello world";
		System.out.println(firstandlast(str));

	}

}
