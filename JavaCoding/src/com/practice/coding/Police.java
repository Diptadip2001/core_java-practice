package com.practice.coding;

public class Police {
	static void OverspeedException(int n) throws CustomException{
		if(n>80) {
			throw new CustomException("Speed Limit Exceeded");
		}
		else {
			System.out.println("All is well");
		}
	}
}
