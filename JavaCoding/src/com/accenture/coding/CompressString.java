package com.accenture.coding;

public class CompressString {
	public static String compress(String str) {
		StringBuffer sb=new StringBuffer();
		int count=1;
		for(int i=1;i<str.length();i++) {
			if(str.charAt(i)==str.charAt(i-1)) {
				count++;
			}
				else {
					sb.append(str.charAt(i-1));
				if(count>1) {
					sb.append(count);
				}
					count=1;
				
				}
		}
			sb.append(str.charAt(str.length()-1));
			if(count>1) {
				sb.append(count);
				
			}
		
		return sb.toString();
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="aaaabbbvvvd";
		System.out.println(compress(str));
	}

}
