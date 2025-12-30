package com.jspider.sort;

public class DemoThread1 extends Thread{
	public void run() {
	for(int a=1;a<=5;a++) {
		System.out.println("DemoThread1 executing()...");
	}
	}

}
