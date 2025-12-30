package com.jspiders.passingandresturningobjects;
class Demo{
	void test() {
		System.out.println("Executing Test()....");
	}
}
class ServiceProder{
	static void display(Demo d) {
		if(d!=null){
			d.test();
		}
	}
	
	static Demo create() {
		Demo d=new Demo();
		return d;
	}
}
public class MainClass1 {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Demo d1=ServiceProder.create();
		ServiceProder.display(d1);
		Demo d2=new Demo();
		ServiceProder.display(d2);
		Demo d3=new Demo();
		ServiceProder.display(d3);
		

	}

}
