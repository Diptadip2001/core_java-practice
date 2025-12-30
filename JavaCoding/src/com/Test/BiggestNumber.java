package com.Test;

import java.util.Scanner;

public class BiggestNumber {
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n1=sc.nextInt();
		int n2=sc.nextInt();
		int n3=sc.nextInt();
		int n4=sc.nextInt();
		int biggest=((n1>n2)&&(n1>n3)&&(n1>n4))?n1:((n2>n3)&&(n2>n4))?n2:(n3>n4)?n3:n4;
		System.out.println(biggest);

	}

}
