package com.jspider.exception;

class InvalidPinCodeexception extends Exception{
	InvalidPinCodeexception() {
		// TODO Auto-generated constructor stub
	}
	InvalidPinCodeexception(String s){
		super(s);
	}
}
class InvalidPin{
	static void check(int pincode)throws InvalidPinCodeexception {
		String pincodeStr = String.valueOf(pincode);
		if(pincodeStr.length()>6) {
			throw new InvalidPinCodeexception("Incorrect pincode");
		}
		else {
			System.out.println("Address generated");
		}
	}
}
public class Program5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			InvalidPin.check(5600788);
		}
		catch(InvalidPinCodeexception e) {
			e.printStackTrace();
		}

	}

}
