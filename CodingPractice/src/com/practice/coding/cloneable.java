package com.practice.coding;

public class cloneable implements Cloneable{
	int hiscore=100;
	public static void main(String[] args) throws CloneNotSupportedException {
		// TODO Auto-generated method stub
		cloneable ref=new cloneable();
		ref.hiscore=200;
		cloneable copy=(cloneable)ref.clone();
		System.out.println(copy.hiscore);
		

	}

}
