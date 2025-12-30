package com.mycode;

import java.util.HashSet;

public class Remove {
	public static int remove(int arr[]) {
		HashSet<Integer>h1=new HashSet<>();
		int index=0;
		for(int i:arr) {
			
			if(!h1.contains(i)) {
				h1.add(i);
				arr[index++]=i;
			}
	
			
		}
		return index;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {1,1,1,2,2,3,4,5,6,6};
		int n=remove(arr);
		
		for(int i=0;i<n;i++) {
			System.out.print(arr[i]+" ");
		}

	}

}
