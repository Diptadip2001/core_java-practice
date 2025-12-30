package com.jspider.twod;

public class BiggestandSmallest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int max=Integer.MIN_VALUE;
		int min=Integer.MAX_VALUE;
		int a[][]= {{10,20,30},{40,50,60},{70,80,90}};
		for(int i=0;i<a.length;i++) {
			for(int j=0;j<a[i].length;j++) {
				if(a[i][j]>max) {
					max=a[i][j];
					
				}
				if(a[i][j]<min) {
					min=a[i][j];
				
			}
			
					

	}
			
			
}
		System.out.println("Smallest "+min+" Biggest "+max);
		
	}
}
