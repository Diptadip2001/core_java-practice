package com.jspider.sort;

public class MainClass7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		DemoThread dt=new DemoThread();
		DemoThread1 dt1=new DemoThread1();
		dt1.start();
		try {
			dt.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		dt.start();
		for(int a=1;a<=5;a++) {
			System.out.println("Sample Thread");
		}
		

	}

}
