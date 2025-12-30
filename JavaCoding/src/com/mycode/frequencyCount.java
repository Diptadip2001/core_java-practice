package com.mycode;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public class frequencyCount {
	public static void frequency(int arr[]) {
		Map<Integer,Integer>map1=new HashMap<>();
		for(int i:arr) {
			map1.put(i, map1.getOrDefault(i,0)+1);
		}
		for(Entry<Integer, Integer> entry:map1.entrySet()) {
			System.out.println(entry.getKey()+":"+entry.getValue());
	
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {1,1,1,2,2,4,5,6,5,6};
		frequency(arr);

	}

}
