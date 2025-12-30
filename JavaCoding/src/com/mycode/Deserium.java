package com.mycode;

import java.util.Scanner;

public class Deserium {



	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		
		int n=sc.nextInt();
		int temp=n;int sum=0;
		int len=String.valueOf(n).length();
		while(temp>0) {
			int rem=temp%10;
			sum=sum+(int)Math.pow(rem,len);
			len--;
			temp=temp/10;
			
			
		}
		if(sum==n) {
			System.out.println("Deserium");
		}
		else {
			System.out.println("No");
		}
	}

}
