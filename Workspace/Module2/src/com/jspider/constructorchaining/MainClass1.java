package com.jspider.constructorchaining;

class city{
	city(){
		System.out.println("New York");
	}
	city(int a){
		this();
		System.out.println("London");
	}
	city(double d){
		this(10);
		System.out.println("Paris");
	}
}

public class MainClass1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		city c=new city(10.5); 

	}

}
