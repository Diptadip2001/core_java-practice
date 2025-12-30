
package com.Test;

import java.util.HashMap;
import java.util.Map.Entry;

public class Frequency2 {
	public static void frequencyString(String str) {
		HashMap<Character,Integer>h1=new HashMap<>();
		
		for(char ch:str.toCharArray()) {
			h1.put(ch, h1.getOrDefault(ch, 0)+1);
		}
		
		for(Entry<Character, Integer> h2:h1.entrySet()) {
			System.out.println(h2.getKey()+":"+h2.getValue());
		}
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String Str="Hello";
		frequencyString(Str);

	}

}
