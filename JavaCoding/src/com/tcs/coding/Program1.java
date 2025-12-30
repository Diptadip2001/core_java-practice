package com.tcs.coding;

import java.util.Scanner;

public class Program1 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String str=sc.nextLine();
		int count1=0;
		int count2=0;
		for(int i=0;i<str.length();i++) {
			if(str.charAt(i)=='#') {
				count1++;
				
			}
			if(str.charAt(i)=='*') {
				count2++;
			}
		}
		if(count1>count2)
		System.out.println(count1-count2);
		else
			System.out.println(count2-count1);
	}
}
