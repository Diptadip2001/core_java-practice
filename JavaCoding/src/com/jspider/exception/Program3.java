package com.jspider.exception;

class OverSpeedException extends RuntimeException{
	OverSpeedException() {
		// TODO Auto-generated constructor stub
	}
	OverSpeedException(String s){
		super(s);
	}
}

class Police{
	static void checkspeed(int speed) {
		if(speed>80) {
			throw new OverSpeedException("Overspeed : Fine Created");
		}
		else {
			System.out.println("Safe drive");
		}
	}
}
public class Program3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			Police.checkspeed(90);
		}
		catch(OverSpeedException e) {
			e.printStackTrace();
		}
	}

}
