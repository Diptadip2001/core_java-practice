package com.accenture.coding;

import java.util.Arrays;

public class Program2 {
	public static int yearrange(int arr[]) {
		Arrays.sort(arr);
		return (arr[arr.length-1]-arr[0]);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int year[]={1995, 2001, 1985, 2010};
		System.out.println(yearrange(year));

	}

}
