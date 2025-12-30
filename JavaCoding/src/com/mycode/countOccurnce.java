package com.mycode;

import java.util.HashMap;
import java.util.Map;

public class countOccurnce {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="This is an example";
		HashMap<Character,Integer>h1=new HashMap<>();
		char ch[]=str.toCharArray();
		for(char ch1:ch) {
			if(ch1!=' ') {
			if(h1.containsKey(ch1)) {
				h1.put(ch1, h1.get(ch1)+1);
			}
			else {
				h1.put(ch1, 1);
			}
		}
		}
		for(Map.Entry entry:h1.entrySet()) {
			System.out.print(entry.getKey()+":"+entry.getValue()+",");
		}

	}

}
