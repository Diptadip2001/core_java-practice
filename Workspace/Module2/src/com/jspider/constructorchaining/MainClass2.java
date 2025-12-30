package com.jspider.constructorchaining;


class food{
	food(){
		System.out.println("Biriyani");
	}
	food(double d){
		this();
		System.out.println("Momos");
	}
	food(String s){
		this(10.5);
		System.out.println("Pizza");
	}
}
public class MainClass2 {
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		food d=new food("Diptadip");

	}

}
