package com.mycode;

import java.util.HashMap;
import java.util.Map;

public class frequencyOfEach {
	public static void frequency(String str) {
		HashMap<Character,Integer>h1=new HashMap<>();
		for(char ch:str.toCharArray()) {
			if(h1.containsKey(ch)) {
				h1.put(ch, h1.get(ch)+1);
			}
			else {
				h1.put(ch, 1);
			}
		}
		for(Map.Entry entry:h1.entrySet()) {
			System.out.print(entry.getKey()+""+entry.getValue()+" ");
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="aaabbbbccfd";
		frequency(str);

	}

}
