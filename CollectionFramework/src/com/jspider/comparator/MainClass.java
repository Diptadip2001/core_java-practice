package com.jspider.comparator;

import java.util.TreeSet;

public class MainClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		TreeSet<Employee>emps=new TreeSet<>();
		emps.add(new Employee(101,"Diptadip",10000.00));
		emps.add(new Employee(102,"Diya",15000.00));
		emps.add(new Employee(103,"Nirav",20000.00));
		emps.add(new Employee(104,"Ashish",25000.00));
		emps.add(new Employee(105,"Jishan",30000.00));
		for(Employee emp1:emps) {
			System.out.printf("%3s",emp1.id+"\t"+emp1.name+"\t"+emp1.Salary);
			System.out.println();
		}
		
	}

}
