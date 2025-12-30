package com.jspider.Object;

public class Student {
	public Student(String name, String qualification, String stream, int yop) {
		super();
		this.name = name;
		this.qualification = qualification;
		this.stream = stream;
		this.yop = yop;
	}
	String name,qualification,stream;
	int yop;
	public String toString() {
		return "name is "+this.name+" "+"qualification is "+this.qualification+" "+ "stream is "+this.stream+" "+"yop "+this.yop;
	}

}
//print all the student who belongs to 23 and 24 passout

//print all the student who belongs to B.Tech from CS,IS,IT background and having minimum 60% percentage

//print all the student details who belongs to either bca or btech holding minimum 50% from 2023 or 2024 passout

//Create a class bike define properties model ,color ,price,initialize using constructor override to string method

//create a class lipstick define the property brand shade cost initialize the property using constructor override to string method
//create minimum 3 objects from each class and store all objects in same array

//print the details of all the objects using for loop
//print the details of all the bike objects only using for loop
//print the details of all the lipstic object using for loop