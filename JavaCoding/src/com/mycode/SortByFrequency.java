package com.mycode;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class SortByFrequency {
	public static String sortByFrequency(String str) {
		HashMap<Character,Integer>h1=new HashMap<>();
		for(char c:str.toCharArray()) {
			h1.put(c, h1.getOrDefault(c, 0)+1);
			
		}
		List<Character>al=new ArrayList<>(h1.keySet());
		al.sort((a,b)->h1.get(b)-h1.get(a));
		StringBuilder sb=new StringBuilder();
		for(char c:al) {
			sb.append(String.valueOf(c).repeat(h1.get(c)));
		}
		return sb.toString();
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="tree";
		System.out.println(sortByFrequency(str));

	}

}
