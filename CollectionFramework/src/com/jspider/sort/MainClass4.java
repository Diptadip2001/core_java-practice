package com.jspider.sort;

import java.util.TreeSet;

public class MainClass4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		TreeSet<Employee1>e1=new TreeSet<Employee1>();
		e1.add(new Employee1(4,"Diptadip",10000.00));
		e1.add(new Employee1(2,"Ashish",15000.00));
		e1.add(new Employee1(3,"Diya",12000.00));
		e1.add(new Employee1(1,"Nirav",14000.00));
		for(Employee1 e2:e1 ) {
			System.out.println(e2.id+"\t"+e2.Salary+"\t"+e2.name);
		}
	}

}
