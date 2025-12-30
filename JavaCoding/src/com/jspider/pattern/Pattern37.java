package com.jspider.pattern;

public class Pattern37 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		for(int i=1;i<=5;i++) {
			for(int j=1;j<=5;j++) {
				if(j==3||i==3||(j==1&&(i/j)!=4)||(i==1&&(j/i)!=2)||i==5&&j!=4||j==5&&i!=2) {
					System.out.printf("%3s","*");
				}
				else {
					System.out.printf("%3s"," ");
				}
			}
			System.out.println();

	}

}
}
