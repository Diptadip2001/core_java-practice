package com.jspider.exception;

class InvalidEmainException extends RuntimeException{
	 InvalidEmainException() {
		// TODO Auto-generated constructor stub
	}
	 InvalidEmainException(String s){
		 super(s);
	 }
}

class CheckEmailAddress{
	static void check(String email) {
		if((!(email.contains("@"))||(email.contains(" " )))){
				throw new InvalidEmainException("Invalid email id");
	}
		else {
			System.out.println("Mail sent");
		}
}
public class Program4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
		CheckEmailAddress.check("diptadipsahamails@gmail.com");
	}
		catch(InvalidEmainException e){
			e.printStackTrace();
		}

}
}
}
