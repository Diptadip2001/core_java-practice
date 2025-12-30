package com.jspider.twod;
public class Transpose {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[][]= {{2,20,30},{40,50,60},{70,80,90}};
		int b[][]=new int[a[0].length][a.length];
		for(int i=0;i<a.length;i++) {
			for(int j=0;j<a[i].length;j++) {
//				a[i][j]=a[j][a.length=i-1];
				b[j][i]=a[i][j];
		}
			
	}
		System.out.println("Transposed matrix is: ");
		for(int i=0;i<b.length;i++) {
			for(int j=0;j<b[i].length;j++) {
				System.out.printf("%3d",b[i][j]);
			}
			System.out.println();
		}

}
}
