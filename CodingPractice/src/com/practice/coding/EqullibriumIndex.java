package com.practice.coding;

public class EqullibriumIndex { 
	public static int equllibrium(int arr[]) {
		int left=0,sum=0;
		for(int i:arr) {
			sum+=i;
		}
		for(int i:arr) {
			sum-=i;
			if(left==sum) {
				return i;
			}
			left+=i;
		}
		return -1;
		
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {1,7,3,6,5,6};
		System.out.println(equllibrium(arr));

	}

}
