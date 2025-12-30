package com.jspider.constructorchaining;
class Amazon{
	Amazon(){
		System.out.println("Code to initialize shopping ");
	}
	Amazon(double s){
		this();
		System.out.println("code to initialize prime vide and music");
	}
}
public class MainClass4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Amazon a=new Amazon(10.5);

	}

}
