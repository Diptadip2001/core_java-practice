package com.mycode;

public class replace0with1 {
	public static int replace(int num) {
		int ans=0;
		int temp=1;
		while(num>0) {
			
			int d=num%10;
			if(d==0) {
				d=1;
			}
			ans=d*temp+ans;
			num=num/10;
			temp=temp*10;
		}
		return ans;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num=30405;
		System.out.println(replace(num));
		

	}

}
