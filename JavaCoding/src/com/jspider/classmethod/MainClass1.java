package com.jspider.classmethod;

class Player1{
	int jerseynumber=18;
}
class Player2{
	int jerseynumber=18;
	public int hashCode() {
		return jerseynumber;
	}
}

public class MainClass1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Player1 p1=new Player1();
		System.out.println(p1.hashCode());
		Player2 p2=new Player2();
		System.out.println(p2.hashCode());
		

	}

}
