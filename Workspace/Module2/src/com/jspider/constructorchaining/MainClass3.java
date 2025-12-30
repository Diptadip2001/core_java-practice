package com.jspider.constructorchaining;

class subject{
	subject(int a){
		this(2.4);
		System.out.println("Core java");
	}
	subject(double d){
		this("abc");
		System.out.println("Web Technology");
	}
	subject(String s){
		System.out.println("Database sql");
	}
}
public class MainClass3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		subject d=new subject(10);
	}

}
