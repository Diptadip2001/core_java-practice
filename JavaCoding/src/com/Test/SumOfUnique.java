package com.Test;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map.Entry;
public class SumOfUnique {
	public static int sumOfUnique(int arr[]){
	HashMap<Integer,Integer>h1=new HashMap<>();
	for(int i:arr) {
		h1.put(i, h1.getOrDefault(i, 0)+1);
	}
	int sum=0;
	for(Entry<Integer, Integer> i:h1.entrySet()) {
		if(i.getValue()==1) {
			sum+=i.getKey();
		}
	}
	return sum;
	
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {1,2,2,3,4,6,7};
		System.out.println(sumOfUnique(arr));

	}

}
