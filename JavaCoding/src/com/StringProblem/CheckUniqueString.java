package com.StringProblem;

import java.util.HashMap;
import java.util.Map;

public class CheckUniqueString {
	public static boolean isUnique(String str) {
		HashMap<Character,Integer>h1=new HashMap<>();
		for(char ch:str.toCharArray()) {
			h1.put(ch, h1.getOrDefault(ch, 0)+1);
		}
		for(Map.Entry<Character,Integer>e1:h1.entrySet()) {
			if(e1.getValue()>1) {
				return false;
			}
			
		}
		return true;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="Abad";
		str=str.toLowerCase();
		System.out.println(isUnique(str));

	}

}
