package com.mycode;

public class equillibriamIndex {
	public static int equiIndex(int n,int arr[]) {
		n=arr.length;
		int lindex;
		int rindex;
		
		for(int i=0;i<n;i++) {
			lindex=0;
			for(int j=0;j<i;j++) {
				lindex+=arr[j];
			}
			rindex=0;
			for(int j=i+1;j<n;j++) {
				rindex+=arr[j];
			}
			if(lindex==rindex) {
				return  i;
			}
		}
		return -1;
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {9, 3, 7, 6, 8, 1, 10}; 
		int n=arr.length;
		System.out.println(equiIndex(n, arr));

	}

}
