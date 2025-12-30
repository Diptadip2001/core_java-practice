package com.jspider.string;

public class Vowels {
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="Ram is good";
		String str1[]=str.split(" ");
		
		for(String word:str1) {
			int count=0;
			for(char ch:word.toCharArray()) {
				if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'||ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U'){
					count++;
					
				}
				
			}
			System.out.println(word+" "+count);
		}
	}

}
