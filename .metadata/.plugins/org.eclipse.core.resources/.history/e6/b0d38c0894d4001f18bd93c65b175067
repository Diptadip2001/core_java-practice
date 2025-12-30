package com.jspider.exception;

public class MainClass8 implements Cloneable {

	int side;
	static void createcopy() throws CloneNotSupportedException{
		MainClass8 s=new MainClass8();
		s.side=100;
		MainClass8 copy=(MainClass8)s.clone();
		System.out.println(copy.side);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			createcopy();
		}
		catch(CloneNotSupportedException e) {
			System.out.println("Clone Operation failed");
		}
	}

}
