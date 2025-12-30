package com.StringProblem;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Frequency {
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a string");
		String str=sc.nextLine();
		HashMap<Character,Integer>h1=new HashMap<>();
		for(int i=0;i<str.length();i++) {
			h1.put(str.charAt(i), h1.getOrDefault(str.charAt(i), 0)+1);
		}
		for(Map.Entry<Character, Integer>map1:h1.entrySet()) {
			System.out.println(map1.getKey()+" "+map1.getValue());
		}

	}

}
