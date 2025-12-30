package com.practice.coding;

public class equals {
	int id=101;
	public boolean equals(Object obj) {
		equals e=(equals)obj;
		if(this.id==e.id) {
			return true;
		}
		else {
			return false;
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		equals e=new equals();
		equals e1=new equals();
		System.out.println(e.equals(e1));
		System.out.println(e==e1);

	}

}
