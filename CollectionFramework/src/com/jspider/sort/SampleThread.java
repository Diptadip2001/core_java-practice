package com.jspider.sort;

public class SampleThread implements Runnable{
	public void run() {
		for(int a=1;a<=5;a++) {
			System.out.println("Sample Thread...");
		}
	}
}
