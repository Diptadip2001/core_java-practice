package com.mycode;

import java.util.Random;

public class DiceRoller {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Random rand=new Random();
		int n1=rand.nextInt(6);
		int n2=rand.nextInt(6);
		System.out.println("The sum of "+n1+ " and " +n2 +" is "+ (n1+n2));

	}

}
