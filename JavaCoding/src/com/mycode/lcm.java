package com.mycode;

public class lcm {
	public static int num(int n1,int n2) {
		int lcm=0;
		int max=n1>n2?n1:n2;
		for(int i=max;i<=n1*n2;i++) {
			if(i%n1==0&&i%n2==0) {
				lcm=i;
				break;
			}
			
		}
		return lcm;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a=36;int b=60;
		System.out.println(num(a,b));

	}

}
