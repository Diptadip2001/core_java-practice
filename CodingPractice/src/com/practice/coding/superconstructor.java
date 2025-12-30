package com.practice.coding;

class Diptadip2{
	Diptadip2(){
		System.out.println("Hello Diptadip");
	}
	
}
class Diptadip1 extends Diptadip2{
	Diptadip1(int x){
		super();
		System.out.println("Hello Diptadip1");
	}
}

public class superconstructor extends Diptadip1{
	public superconstructor(double d) {
		// TODO Auto-generated constructor stub
		super(10);
		System.out.println("Hello super constructor");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		superconstructor s=new superconstructor(10.5);
		
	}

}
