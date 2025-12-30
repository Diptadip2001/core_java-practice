package com.Test;

import java.util.HashMap;
import java.util.Map.Entry;

public class Frequency {
	public static void frequency(int arr[]) {
		HashMap<Integer,Integer>h1=new HashMap<>();
		for(int i:arr) {
			h1.put(i, h1.getOrDefault(i,0)+1);
		}
		for(Entry<Integer, Integer>entry1:h1.entrySet()) {
			System.out.println(entry1.getKey()+":"+entry1.getValue());
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {1,1,1,2,2,4,5,6,5,6};
		frequency(arr);

	}

}
