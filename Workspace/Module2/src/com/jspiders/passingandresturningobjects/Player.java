package com.jspiders.passingandresturningobjects;

import java.util.Scanner;

class Demo4{
	int pid;
	int highestscore;
	Demo4(int pid,int highestscore){
		this.pid=pid;
		this.highestscore=highestscore;
		
	}
}

class playerRoster{
	static void displayPlayerInfo(Demo4 p1) {
		if(p1!=null) {
		System.out.println("Player id is "+p1.pid);
		System.out.println("Player highest score is "+p1.highestscore);
		}
	}
	static Demo4 createPlayer() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the player id");
		int pid=sc.nextInt();
		System.out.println("Enter the highest score");
		int highest=sc.nextInt();
		Demo4 s1=new Demo4(pid,highest);
		return s1;
	}
	
}
public class Player {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Demo4 s1=playerRoster.createPlayer();
		playerRoster.displayPlayerInfo(s1);
	}

}
