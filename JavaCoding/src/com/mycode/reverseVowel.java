package com.mycode;

public class reverseVowel {
	public static boolean isVowel(char ch) {
		return (ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'||ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U');
	}
	public static String reverse(String str) {
		char ch[]=str.toCharArray();
		String vowel=" ";
		int j=0;
		for(int i=0;i<ch.length;i++) {
			if(isVowel(ch[i])) {
				vowel+=ch[i];
				j++;
			}
		}
		for(int i=0;i<ch.length;i++) {
			if(isVowel(ch[i])) {
				ch[i]=vowel.charAt(j--);
			}
		}
		return String.valueOf(ch);
	}
	


	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="Hello";
		System.out.println(reverse(str));

	}

}
