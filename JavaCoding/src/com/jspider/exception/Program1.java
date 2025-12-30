package com.jspider.exception;

class CustomException extends Exception{
	CustomException(){
		
	}
	CustomException(String s){
		super(s);
	}
}
class Trigger{
	static void event(int num) throws CustomException{
		if(num%2==0&&num%5==0) {
			CustomException e=new CustomException("User Defined Custom Exception");
			throw e;
		}
		else {
			System.out.println("All is well");
		}
	}
}
public class Program1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			Trigger.event(15);
			Trigger.event(20);
		}
		catch(CustomException e){
			e.printStackTrace();
		}

	}

}
