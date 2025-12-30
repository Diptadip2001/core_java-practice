package com.jspider.sort;

public class DemoThread extends Thread{
	public void run() {
		for(int a=1;a<=5;a++) {
		System.out.println("Demo thread");
		}
	}
}
