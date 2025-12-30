package com.mycode;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class occurence {
	public static void occurenceOfString(String str) {
		LinkedHashMap<String,Integer>h1=new LinkedHashMap<>();
		String str1[]=str.split(" ");
		for(String ch:str1) {
			if(h1.containsKey(ch)) {
				h1.put(ch, h1.get(ch)+1);
			}
			else {
				h1.put(ch, 1);
			}
		}
		System.out.print("{");
		for(Map.Entry<String,Integer> entry:h1.entrySet()) {
			System.out.print(entry.getKey()+"-"+entry.getValue()+",");
			
		}
		System.out.print("}");
//		System.out.println(h1);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="I love love india I respect";
		occurenceOfString(s);

	}

}
