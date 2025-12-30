package com.mycode;

public class binaryToDecimal {
	public static void d2b(int num) {
		int arr1[]=new int[32];
		
		int index=0;
		while(num>0) {
			arr1[index++]=num%2;
			num/=2;
		}
		for(int i=index-1;i>=0;i--) {
			System.out.print(arr1[i]+" ");
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num=28;
		d2b(num);

	}

}
