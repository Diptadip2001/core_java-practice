package com.Diptadip.recursion;

public class BinarySearch {
	public static int binarysearch(int s,int e,int target,int arr[]) {
		if(s>e){
			return -1;
		}
		int m=s+(e-s)/2;
		if(arr[m]==target) {
			return m; 
		}
		if(target<arr[m]) {
			return binarysearch(s, m-1, target, arr);
		}
		else {
			return binarysearch(m+1, e, target, arr);
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 int a[] = { 2, 3, 4, 10, 40 };
		 int target=10;
		 int e=a.length-1;
		 int s=0;
		 System.out.println(binarysearch(s, e, target, a));

	}

}
