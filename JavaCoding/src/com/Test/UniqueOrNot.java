package com.Test;

import java.util.HashMap;
import java.util.Map.Entry;

public class UniqueOrNot {
	public static boolean uniqueness(int arr[]) {
		HashMap<Integer,Integer>h1=new HashMap<>();
		for(int i:arr) {
			h1.put(i, h1.getOrDefault(i, 0)+1);
		}
		for(Entry<Integer,Integer> e1:h1.entrySet()) {
			if(e1.getValue()>1) {
				return false;
				
			}
		}
		return true;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {1,2,2,3,4,6,7};
		System.out.println(uniqueness(arr));

	}

}
