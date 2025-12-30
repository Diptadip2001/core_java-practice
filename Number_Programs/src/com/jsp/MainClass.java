package com.jsp;

class Demo1{
	int x=20;
	void test() {
		System.out.println("A");
		System.out.println("B");
		System.out.println("C");
	}
}
class Sample extends Demo1{
	int x=20;
	void play() {
		int x=30;
		System.out.println(x);
		System.out.println(this.x);
		System.out.println(super.x);
	}
	void test() {
		super.test();
		System.out.println("D");
		System.out.println("E");
		System.out.println("F");
	}
}

public class MainClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Sample s=new Sample();
		s.test();
		s.play();

	}

}
