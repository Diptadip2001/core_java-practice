package com.jspider.string;

public class Toggle {
	public static String toggle(String str) {
		StringBuilder sb=new StringBuilder();
		
		for(int i=0;i<str.length();i++) {
			char ch=str.charAt(i);
			if(ch>='a'&&ch<='z') {
				ch=(char)(ch-'a'+'A');
			}
			else {
				ch=(char)(ch+'a'-'A');
			}
			sb.append(ch);
		}
		return sb.toString();
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="Diptadip";
		System.out.println(toggle(str));

	}

}
