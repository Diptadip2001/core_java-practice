package com.dip.lambda;

import java.util.HashMap;

public class Map {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HashMap<String,Integer>h1=new HashMap<>();
		h1.put("Java", 8);
		h1.put("Spring", 5);
		h1.put("Lambda",1);
		h1.forEach((key,value)->System.out.println(key+":"+value));

	}

}
