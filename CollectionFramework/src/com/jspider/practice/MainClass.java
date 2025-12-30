package com.jspider.practice;

import java.util.TreeSet;

public class MainClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		NameComparator n1=new NameComparator();
		SalaryCompartor s1=new SalaryCompartor();
		IdCompararor i1=new IdCompararor();
		TreeSet<Employee> e1=new TreeSet<Employee>(n1);
		TreeSet<Employee> e2=new TreeSet<Employee>(s1);
		TreeSet<Employee> e3=new TreeSet<Employee>(i1);
		e1.add(new Employee(10, "Diptadip", 150000.00));
		e1.add(new Employee(9, "Diya", 12000.0));
		for(Employee e:e1) {
		System.out.println(e.id+"\t"+e.name+"\t"+e.Salary);
		
		}
	}

}
