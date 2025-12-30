package com.jspider.exception;

import java.security.InvalidAlgorithmParameterException;

class InavlidMobileNumberException extends Exception{
	InavlidMobileNumberException(){
		
	}
	InavlidMobileNumberException(String s){
		super(s);
	}
}

class MobileNumberverify {
	static void verify(String s) throws InavlidMobileNumberException{
		if(s.length()>9) {
//			InavlidMobileNumberException obj=new InavlidMobileNumberException("Enter valid mobile number");
//			throw obj;
			throw new InavlidMobileNumberException("Enter valid mobile number");
		}
		else {
			System.out.println("Send OTP");
		}
	}
}
public class Program2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			MobileNumberverify.verify("8088253187");
		}
		catch(InavlidMobileNumberException e) {
			e.printStackTrace();
		}

	}

}
