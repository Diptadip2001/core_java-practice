package com.accenture.coding;

public class MainClass1 {
	public static String tcs(int arr[],int n) {
		int remainBalance=n;
		StringBuilder sb=new StringBuilder();
		for(int i=0;i<arr.length;i++) {
			if(arr[i]<=remainBalance) {
				sb.append("1");
				remainBalance-=arr[i];
			}
			else {
				sb.append("0");
			}
		}
		return sb.toString();
	}
	public static void main(String[] args) {
		int arr[]= {5,6,3,5,7,1};
		int k=6;
		System.out.println(tcs(arr,k));
	}

}
