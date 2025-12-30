package com.accenture.coding;

import java.util.Arrays;

public class CountVowelandConsonent {
	public static int[] count(String str) {
		int vowel=0;
		int consonent=0;
		for(char c:str.toCharArray()) {
			if(Character.isAlphabetic(c)) {
				if("aeiouAEIOU".indexOf(c)!=-1) {
					vowel++;
				}
				else {
					consonent++;
				}
			}
			
		}
		return new int[] {vowel,consonent};
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="Hello Diptadip";
		int b[]=count(str);
		System.out.println(Arrays.toString(b));

	}

}
