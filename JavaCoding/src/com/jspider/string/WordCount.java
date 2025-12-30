package com.jspider.string;

public class WordCount {
	public static int wordCount(String str) {
		int count=0;
		char ch[]=str.toCharArray();
		for(int i=0;i<ch.length;i++) {
			
			if((i==0&&ch[i]!=' ')||(ch[i]!=' '&&ch[i-1]==' ')) {
				count++;
			}
			
		}
		return count;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="ram is good";
		System.out.println(wordCount(str));

	}

}
