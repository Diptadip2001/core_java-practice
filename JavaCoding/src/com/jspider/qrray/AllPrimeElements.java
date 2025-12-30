package com.jspider.qrray;

public class AllPrimeElements {
	public static boolean isPrime(int n) {
		if( n<2) {
			return false;
		}
		for(int i=2;i<=Math.sqrt(n);i++) {
			if(n%i==0) {
				return false;
			}
			
		}
		return true;
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {5,4,6,7,2};
		for(int i:arr) {
			if(isPrime(i)) {
				System.out.println(i+" ");
			}
		}

	}

}
