package com.jspider.sort;

public class Transaction {
	static void transaction(Card c) {
		if(c!=null) {
			c.swipe();
		}
	}
}
