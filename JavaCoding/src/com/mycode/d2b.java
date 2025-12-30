package com.mycode;

public class d2b {
	public static void binaryToDecimal(int n) {
		int bin[]=new int[32];
		int i=0;
		while(n>0) {
			bin[i++]=n%2;
			
			n/=2;
		}
		for(int index=i-1;index>=0;index--) {
			System.out.print(bin[index]+" ");
		}
		return;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=18;
		binaryToDecimal(n);

	}

}
