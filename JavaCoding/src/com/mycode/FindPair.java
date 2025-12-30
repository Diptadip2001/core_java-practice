package com.mycode;

import java.util.HashSet;
import java.util.Set;

public class FindPair {
	public static void findpair(int arr[],int target) {
		Set<Integer>s1=new HashSet<>();
		for(int i:arr) {
			int complement=target-i;
			if(s1.contains(complement)) {
				System.out.println("Pair found in ("+i+","+complement+")");
			}
			s1.add(i);
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        int arr[] = {1, 4, 2, 3, 5, 7, 8, 6};
        int target = 9;
        findpair(arr, target);

	}

}
