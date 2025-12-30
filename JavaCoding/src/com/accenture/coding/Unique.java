package com.accenture.coding;

import java.util.HashSet;
import java.util.Set;

public class Unique {
	public static int unique(String str) {
		Set<Character>set1=new HashSet<>();
		Set<Character>set2=new HashSet<>();
		for(char ch:str.toCharArray()) {
			if(!set1.add(ch)) {
				set2.add(ch);
			}
			
		}
		return set2.size();
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="abcdabc";
		System.out.println(unique(str));

	}

}
