package com.tcs.coding;

public class Program2 {
	static int toggle(int n) {
		int result=0;
		
		String str2="";
		if(n==0) {
			str2="1"+str2;
		}
		while(n>0) {
			int rem=n%10;
			if(rem==0) {
				str2="1"+str2;
				
			}
			else{
				str2="0"+str2;
			}
			n/=10;
		}
		return Integer.parseInt(str2);
	}
//	static int b2d(int n) {
//		String b=Integer.toString(n);
//		int pow=1;
//		int result=1;
//		int sum=0;
//		for(int i=0;i<b.length();i++) {
//			if(b.charAt(i)==1) {
//				result=result*pow;
//				sum=sum+result;
//			}
//			pow=pow*2;
//		}
//		return sum;
//	}
	public static void main(String[] args) {
		int n=1010;
		System.out.println(toggle(n));
	}
}
