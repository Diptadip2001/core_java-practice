package com.practice.coding;

public class Example {
	int val;
	Example(int val){
		this.val=val;
	}
	void test() {
		System.out.println(this);
		System.out.println(this.val);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Example e1=new Example(10);
		e1.test();
		Example e2=new Example(20);
		e2.test();
	}
	}


