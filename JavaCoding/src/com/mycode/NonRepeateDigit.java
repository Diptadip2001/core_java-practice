package com.mycode;


import java.util.Scanner;

public class NonRepeateDigit {
	public static boolean nonReapeartedDigit(int n1) {
		boolean[]visited=new boolean[10];
	while(n1>0) {
		if(visited[n1%10]) {
			return false;
		}
		visited[n1%10]=true;
		n1/=10;
	}
		return true;
	}
	public static int countnumber(int n1,int n2) {
		int count=0;
		for(int i=n1;i<=n2;i++) {
			if(nonReapeartedDigit(i)) {
				count++;
			}
		}
		return count;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);
        int n1 = scanner.nextInt();
        int n2 = scanner.nextInt();
        scanner.close();
        System.out.println(countnumber(n1, n2));

	}

}
