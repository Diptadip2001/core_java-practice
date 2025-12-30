package com.accenture.coding;

public class Test1 {
	public static String changeSpecial(String str) {
		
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
		return new String(ch);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="s@ttr$ing!";
		System.out.println(changeSpecial(str));

	}

}
