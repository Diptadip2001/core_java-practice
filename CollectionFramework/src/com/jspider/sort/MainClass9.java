package com.jspider.sort;

public class MainClass9 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Card c=new Card();
		Transaction.transaction(c);
		DebitCard d=new DebitCard();
		Transaction.transaction(d);
		CreditCard c1=new CreditCard();
		Transaction.transaction(c1);

	}

}
