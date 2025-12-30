package com.jspider.exception;

public class MainClass2 implements Cloneable{
	int hiScore=1000;
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		MainClass2 ref=new MainClass2();
		ref.hiScore=5000;
		try {
			MainClass2 copy=(MainClass2) ref.clone();
			System.out.println(copy.hiScore);
		}
		catch (CloneNotSupportedException e) {
			// TODO: handle exception
			System.out.println("Cloning failed : Object isn not Cloneable type");
		}

	}

}
