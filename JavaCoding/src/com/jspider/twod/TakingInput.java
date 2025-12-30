package com.jspider.twod;

import java.util.Scanner;

public class TakingInput {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number of rows");
		int row=sc.nextInt();
		System.out.println("Enter the number of cols");
		int col=sc.nextInt();
		int a[][]=new int[row][col];
		System.out.println("Enter "+(row*col)+" size of array");
		for(int i=0;i<row;i++) {
			for(int j=0;j<col;j++) {
				a[i][j]=sc.nextInt();
			}
			System.out.println();
		}
		for(int i=0;i<row;i++) {
			for(int j=0;j<col;j++) {
				System.out.print(a[i][j]+" ");
			}
			System.out.println();
		}

	}

}
