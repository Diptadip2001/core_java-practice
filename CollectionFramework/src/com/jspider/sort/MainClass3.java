package com.jspider.sort;

import java.util.TreeSet;

public class MainClass3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		IdComparator id=new IdComparator();
		SalaryComaparator sal=new SalaryComaparator();
		NameComparator name=new NameComparator();
		TreeSet<Employee> e1=new TreeSet<Employee>(id);
		TreeSet<Employee> e2=new TreeSet<Employee>(sal);
		TreeSet<Employee> e3=new TreeSet<Employee>(name);
		e1.add(new Employee(4,"Diptadip",10000.00));
		e1.add(new Employee(2,"Ashish",15000.00));
		e1.add(new Employee(3,"Diya",12000.00));
		e1.add(new Employee(1,"Nirav",14000.00));
		e2.add(new Employee(4,"Diptadip",10000.00));
		e2.add(new Employee(2,"Ashish",15000.00));
		e2.add(new Employee(3,"Diya",12000.00));
		e2.add(new Employee(1,"Nirav",14000.00));
		e3.add(new Employee(4,"Diptadip",10000.00));
		e3.add(new Employee(2,"Ashish",15000.00));
		e3.add(new Employee(3,"Diya",12000.00));
		e3.add(new Employee(1,"Nirav",14000.00));
		for(Employee e:e1) {
			System.out.println(e.id+"\t"+e.name+"\t"+e.Salary);
			
		}
		for(Employee e:e2) {
			System.out.println(e.id+"\t"+e.name+"\t"+e.Salary);
		}
		for(Employee e:e3) {
			System.out.println(e.id+"\t"+e.name+"\t"+e.Salary);
		}
		

	}

}
