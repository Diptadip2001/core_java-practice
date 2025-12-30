package com.StringProblem;

import java.util.HashSet;
import java.util.Set;

public class RemoveDuplicates {
	public static String remove(String str) {
		Set<Character>set1=new HashSet<>();
		for(int i=0;i<str.length();i++) {
			set1.add(str.charAt(i));
			
		}
		return set1.toString();
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="google";
		System.out.println(remove(str));

	}

}
