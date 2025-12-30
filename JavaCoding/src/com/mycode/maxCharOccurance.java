package com.mycode;

import java.util.HashMap;
import java.util.Map;

public class maxCharOccurance {
	public static char getMax(String str) {
		HashMap<Character,Integer>map1=new HashMap<>();
		str=str.toLowerCase();
		for(char ch:str.toCharArray()) {
			map1.put(ch, map1.getOrDefault(ch,0)+1);
		}
		char maxChar=' ';
		int maxCount=-1;
		 for (Map.Entry<Character, Integer> entry : map1.entrySet()) {
	            if (entry.getValue() > maxCount) {
	                maxChar = entry.getKey();
	                maxCount = entry.getValue();
	            }
	        }
		return maxChar;
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str = "sample string";

        // Function call to get the maximum occurring character
        char maxChar = getMax(str);

        System.out.println("Maximum occurring character: " + maxChar);

	}

}
