package com.Test;

import java.util.Scanner;

public class CheckValid {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the date in number");
		int d=sc.nextInt();
		System.out.println("Enter the month in number");
		int m=sc.nextInt();
		System.out.println("Enter the year in number");
		int y=sc.nextInt();
		
		if((m==4||m==6||m==9||m==11)&&d>30) {
			System.out.println("Not valid");
		}
		else if(((y%400==0)||(y%4==0&&y%100!=0))&& (m==2)&&(d>29)) {
			System.out.println("Not valid");
		}
		else if(((m==1)||(m==3)||(m==5)||(m==7)||(m==10)||(m==12))&&d>31) {
			System.out.println("Not valid");
		}
		System.out.println("Valid");
	}

}
