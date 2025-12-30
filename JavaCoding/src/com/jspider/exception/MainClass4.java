package com.jspider.exception;

class Demo{
	void test() {
		System.out.println("Executing test()....");
	}
}

public class MainClass4 {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			
			Demo d=(Demo)Class.forName("com.jspider.exception").newInstance();
			d.test();
		}
		catch(ClassNotFoundException e) {
			System.out.println("No such class Exists");
		}
		catch(IllegalAccessException e) {
			System.out.println("Access Denied");
		}
		catch (InstantiationException e) {
			// TODO: handle exception
			System.out.println("Object Creation Failed");
		}

	}

}
