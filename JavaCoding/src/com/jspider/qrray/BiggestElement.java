package com.jspider.qrray;
import java.util.Scanner;
import java.util.Arrays;

public class BiggestElement {
	public static int biggest(int arr[]) {
		Arrays.sort(arr);
		return arr[0];
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size of the array");
		int n=sc.nextInt();
		int arr[]=new int[n];
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
		}
		int b=biggest(arr);
		System.out.println(b);

	}

}
