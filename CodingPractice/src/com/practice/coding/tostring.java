package com.practice.coding;

public class tostring {
int eid=101;
public boolean equals(Object obj) {
	tostring s=(tostring)obj;
	if(this.eid==s.eid) {
		return true;
	}
	else {
		return false;
	}
}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		tostring s=new tostring();
		tostring s1=new tostring();
		System.out.println(s.equals(s1));
		System.out.println(s==s1);

	}

}
