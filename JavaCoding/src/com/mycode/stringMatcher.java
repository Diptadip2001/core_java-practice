package com.mycode;
import java.util.Scanner;
import java.util.ArrayList;
public class stringMatcher {
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		sc.nextLine();
		ArrayList<String>al=new ArrayList<String>(n);
		for(int i=0;i<n;i++) {
			String b=sc.nextLine();
			al.add(b);
		}
		String c=sc.nextLine();
		if(al.contains(c)) {
			System.out.println("True");
		}
		else {
			System.out.println("False");
		}
		
		

	}

}
