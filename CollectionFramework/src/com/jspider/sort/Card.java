package com.jspider.sort;

public class Card {
	void swipe() {
		System.out.println("Select Debit card/Credit card");
	}

}
class DebitCard extends Card{
	@Override
	void swipe() {
		// TODO Auto-generated method stub
		System.out.println("Instant Debit");
	}
}
class CreditCard extends Card{
	 void swipe() {
		// TODO Auto-generated method stub
		 System.out.println("Debit after limited time period");
	}
}
