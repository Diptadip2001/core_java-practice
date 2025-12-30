package com.practice.coding;

public class MainClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			Police.OverspeedException(100);
		}
		catch(CustomException e) {
			e.printStackTrace();
		}

	}

}
