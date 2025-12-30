package com.jspider.iterator;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;

public class Iterator1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Main method started");
		ArrayList<Integer>al1=new ArrayList<Integer>();
		al1.add(100);
		al1.add(200);
		al1.add(300);
		al1.add(400);
		al1.add(500);
		Iterator it= al1.iterator();
		while(it.hasNext()) {
			Integer i=(Integer) it.next();
			System.out.println(i);
			
		}
		System.out.println("Use list iterator");
		ListIterator<Integer>list_itr=al1.listIterator();
		System.out.println("List elements in forward direction");
		while(list_itr.hasNext()) {
			Integer i=(Integer)list_itr.next();
			System.out.println(i);
		}
		System.out.println("Start of list iterator in backward direction");
		while(list_itr.hasPrevious()) {
			Integer i=list_itr.previous();
			System.out.println(i);
		}
		System.out.println("Main method ended");

	}

}
