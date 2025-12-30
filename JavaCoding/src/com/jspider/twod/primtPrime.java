package com.jspider.twod;

public class primtPrime {
	public static boolean isPrime(int n) {
		for(int i=2;i<Math.sqrt(n);i++) {
			if(n%i==0) {
				return false;
			}
		}
		return true;

	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[][]= {{2,20,30},{40,50,60},{70,80,90}};
		for(int i=0;i<a.length;i++) {
			for(int j=0;j<a[i].length;j++) {
				if(isPrime(a[i][j])) {
					System.out.println(a[i][j]);
				}
			}

	}

}
}